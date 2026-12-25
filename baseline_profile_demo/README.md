# Baseline Profile Demo

最小 Kotlin Android 示例：用**真实的类加载 / 字节码 / 解析 / 哈希 / 排序 / View inflate** 模拟冷启动时一堆 SDK 初始化，用来验证 Baseline Profile 对冷启动的收益。

打开方式：Android Studio → Open → 选择本目录 `baseline_profile_demo/`。

## 为什么不用 `Thread.sleep` 模拟 SDK 初始化？

这是面试里很常见的追问。

`Thread.sleep` 只是让线程挂起，**几乎不执行应用自己的字节码**。同样，如果热点落在已经编译好的 native 代码里（例如 `MessageDigest` SHA-256），AOT 也几乎帮不上忙。Baseline Profile 优化的是 ART 在冷启动路径上的两件事：

1. **类加载**：profile 里标记为 Startup 的类，会在启动时被预加载，减少主线程上的 class loading / verification。
2. **方法 AOT 编译**：profile 里的 Hot / Startup 方法会被 `speed-profile` 提前编译成机器码。没有 profile 时，这些方法往往先走解释器，再靠 JIT 慢慢热起来。

`sleep` 的耗时发生在内核等待上，AOT 编译节省的是 **0 ms**。所以你会看到“加了 Baseline Profile，冷启动数字几乎不变”，然后误以为 Baseline Profile 没用。

本 demo 在 `Application.onCreate` 里先 `Class.forName` 加载全部假 SDK 类，再串行初始化 38 个假 SDK。每个 SDK 都会：

- 加载自己的 Parser / Cache / Hasher / Index / Validator / Record / Config 等类
- 解析结构化 payload
- 建 `HashMap` / `LinkedHashMap`、排序
- 做多轮纯 Kotlin 整数混合（避免把热点放到 native SHA-256）

`MainActivity` 再 inflate 一批卡片。这些都是真实 CPU 和类加载工作，Baseline Profile 才能量出差异。

## 屏幕上能看到什么

- 冷启动分段耗时：`Process.getStartElapsedRealtime()` → `Application.onCreate` 起止 → `MainActivity.onCreate` 起止 → `Choreographer` 第一帧
- `ProfileVerifier`：当前是否 `compiledWithProfile`
- 假 SDK 的 module 数、初始化耗时、checksum
- 同样的时间戳会打到 logcat，tag 为 `BaselineProfileDemo`，汇总行以 `COLD_START` 开头

第一帧到来时会调用 `reportFullyDrawn()`，方便 `adb shell am start -W` 对齐。

## 必须用 benchmark / release，不要用 debug 下结论

`debug` 包 `debuggable=true`，ART 会关掉大部分 AOT 优化，Baseline Profile 的收益会被掩盖。

本项目提供：

- `debug`：只适合改 UI
- `release`：`debuggable=false`，`profileable=true`，并用 debug keystore 签名，方便直接安装
- `benchmark`：从 release 复制，同样不可调试、可 profile，适合反复测冷启动

Android Studio 里把 Build Variant 切到 `benchmark` 再 Run。命令行：

```bash
cd baseline_profile_demo
./gradlew :app:assembleBenchmark :app:testDebugUnitTest
adb install -r app/build/outputs/apk/benchmark/app-benchmark.apk
```

包名：`com.example.baselineprofiledemo`

## 在 Android Studio 里做 before / after

1. 用 Android Studio 打开 `baseline_profile_demo/`，等 Gradle Sync 完成。
2. Build Variants 选 `benchmark`。
3. 安装到模拟器或真机后，先做 **Before（无编译优化）**：

```bash
adb shell am force-stop com.example.baselineprofiledemo
adb shell cmd package compile --reset com.example.baselineprofiledemo
```

4. 从桌面点图标冷启动，或：

```bash
adb shell am start -W -n com.example.baselineprofiledemo/.MainActivity
```

5. 记下屏幕上的 `Total to first frame`，以及 logcat 的 `COLD_START` 行。多测几次，丢掉第一次 outlier 也可以，但每次都要 `force-stop` 保证是冷启动。
6. 再做 **After（应用 Baseline Profile）**。侧载 APK 不会走 Play 的云端 profile，必须先把 APK 里的 baseline profile 装进系统，再编译。`ProfileInstaller` 默认会在首帧后延迟约 5 秒才尝试安装；本 demo 在第一帧之后也会主动 `ProfileInstaller.writeProfile()`。更稳妥的手动步骤：

```bash
adb shell am start -W -n com.example.baselineprofiledemo/.MainActivity
# 等 1～2 秒，让 writeProfile 跑完；也可强制广播安装
adb shell am broadcast -a androidx.profileinstaller.action.INSTALL_PROFILE \
  -n com.example.baselineprofiledemo/androidx.profileinstaller.ProfileInstallReceiver
adb shell am force-stop com.example.baselineprofiledemo

# 按已安装的 profile 做 speed-profile 编译（等价于后台 dexopt 完成后的状态）
adb shell cmd package compile -m speed-profile -f -v com.example.baselineprofiledemo
```

7. **先确认编译状态真的变成了 `speed-profile`**。如果 profile 没装上，这条命令会悄悄退回 `verify`，before / after 就会几乎一样：

```bash
adb shell dumpsys package dexopt | grep -A3 baselineprofiledemo
```

`--reset` 之后应看到 `status=verify`；After 应看到 `status=speed-profile`。然后再多次冷启动，对比 `Total to first frame` 和 `Application.onCreate` 耗时。

## 用 adb 批量对比

```bash
PKG=com.example.baselineprofiledemo
ACT=$PKG/.MainActivity

measure() {
  local label="$1"
  echo "===== $label ====="
  for i in 1 2 3 4 5; do
    adb shell am force-stop "$PKG"
    adb logcat -c
    adb shell am start -W -n "$ACT" | grep -E 'TotalTime|WaitTime'
    adb logcat -d -s BaselineProfileDemo:I | grep COLD_START | tail -1
    sleep 1
  done
}

adb install -r app/build/outputs/apk/benchmark/app-benchmark.apk

adb shell cmd package compile --reset "$PKG"
measure "BEFORE reset / interpreter"

adb shell am start -W -n "$ACT" >/dev/null
sleep 2
adb shell am broadcast -a androidx.profileinstaller.action.INSTALL_PROFILE \
  -n "$PKG/androidx.profileinstaller.ProfileInstallReceiver"
adb shell cmd package compile -m speed-profile -f -v "$PKG"
adb shell dumpsys package dexopt | grep -A3 "$PKG"
measure "AFTER speed-profile / Baseline Profile"
```

`am start -W` 的 `TotalTime` 是系统侧的启动耗时；应用内 `COLD_START total=...` 是进程起点到第一帧，两者一起看更稳。

可选：如果以后要上 Macrobenchmark，再加独立的 `benchmark` 测试模块即可。本仓库为了让 Android Studio 一次打开就能跑，保持单模块 `:app`，用手动 `compile --reset` vs `speed-profile` 验证同一件事。

## 预期看到什么数字

具体毫秒数取决于设备和模拟器负载，不要背绝对值。方向应当稳定：

- **Before (`compile --reset`)**：`Application.onCreate` 明显更长。解释执行 + 冷类加载会把 38 个 SDK 的 parse/hash/sort 放大。这台 x86_64 模拟器上，第一帧还包含 SwiftShader 噪声，所以对比时优先看 `Application.onCreate` 和 `COLD_START` 日志。
- **After (`speed-profile`)**：同一段 SDK 初始化和总冷启动下降。`dumpsys package dexopt` 必须是 `status=speed-profile`。`ProfileVerifier` 在 profile 已安装且编译完成后应变为 `compiledWithProfile=true`；`installResult=0` 表示系统里还没有可用的 reference profile。
- **debug 包**：即使手动 `speed-profile`，收益也通常不明显，因为 debuggable 限制了 AOT。
- **如果把 SDK 初始化改回 `Thread.sleep(800)`**：before / after 几乎一样。sleep 的 800 ms 不会因为 AOT 变成 500 ms。
- **如果热点是一条跑很久的循环**：ART 可能通过 JIT / OSR 在同一次冷启动里就把这个方法编译掉，before / after 差距会被缩小。所以本 demo 把成本分散到大量只执行几次的类和方法上，并显式 `Class.forName`。

模拟器（尤其是 x86_64 + SwiftShader）噪声比真机大，所以要看多次平均值，而不是单次。真机上差异通常更干净。

本 demo 没有开 R8 minify，这样 `baseline-prof.txt` 里的类名和方法签名与源码一致，方便对照。生产应用如果 minify，需要让 AGP 把 human-readable profile 映射到混淆后的名字；`androidx.profileinstaller` 和 AGP 会处理打包。

## Baseline Profile 是怎么进 APK 的

- 热点类和方法写在 `app/src/main/baseline-prof.txt`（由 `tools/generate_sdk_modules.py` 按 SDK 模块生成，可再跑一遍）。类规则不带 `HSP` 前缀，方法规则才带 `H`/`S`/`P`。
- AGP 把它编译进 APK 的 `assets/dexopt/baseline.prof`。
- 依赖 `androidx.profileinstaller:profileinstaller`，应用启动后把 profile 安装到系统，供后续 dexopt / `speed-profile` 使用。

重新生成 SDK 模块和 profile：

```bash
python3 tools/generate_sdk_modules.py
```

## 面试时可以怎么讲

1. Baseline Profile 解决的是冷启动路径上的 class loading 和解释执行，不是“让 sleep 变快”。
2. 验证时必须用 non-debuggable 包，并对比 `compile --reset` 和 `speed-profile`。
3. 指标至少要有 TTID / 第一帧，最好再拆 `Application.onCreate`。
4. Profile 要覆盖真正的启动热点；漏掉 `Application` 和首屏 inflate 相关类，收益会打折。
5. 生产上还可以再加 Startup Profile、Macrobenchmark `CompilationMode.Partial`，以及避免在主线程做过多 SDK 初始化。本 demo 故意把重活放在主线程，只是为了把差异放大到能看见。
