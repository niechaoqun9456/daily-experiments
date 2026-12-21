# 方案 2 Demo：公共 Navigator 接口

Feature 之间不能互相依赖。方案 2 把跳转契约放到 `:navigation-api`，由 `:navigation-impl` 实现真正的 `startActivity`。各 feature 只依赖接口。

```
:feature-order    -->  :navigation-api  <--  :feature-detail
:feature-profile  -->         ^
                              |
                       :navigation-impl  -->  :feature-order
                              ^               :feature-detail
                              |               :feature-profile
                            :app
```

## 模块职责

| 模块 | 依赖 | 职责 |
|---|---|---|
| `:navigation-api` | 无业务模块 | `AppNavigator` 契约：`openOrderList` / `openOrderDetail` / `openUserProfile` |
| `:feature-order` | `:navigation-api` | 订单列表。点订单走 `openOrderDetail`，点资料走 `openUserProfile` |
| `:feature-detail` | `:navigation-api` | 订单详情。可再跳到用户资料 |
| `:feature-profile` | `:navigation-api` | 用户资料。可再跳到订单详情 |
| `:navigation-impl` | api + 三个 feature | 唯一知道目标 Activity 的地方 |
| `:app` | `:navigation-impl` | 组装 `DemoApp`，注入 Navigator，启动后进入订单列表 |

`:feature-order` 的 Gradle 依赖里没有 `:feature-detail` 或 `:feature-profile`。

接口方法带了 `Context`，这样实现可以用当前页面 `startActivity`，返回栈也正常。方案说明里的示例省略了这个参数。

## 运行

```bash
source /usr/local/bin/flutter-android-env
bash ../.cursor/start-android-emulator.sh
./gradlew :app:installDebug
adb shell am start -n com.example.modularnav/.MainActivity
```

验证隔离：

```bash
./gradlew :feature-order:dependencies --configuration debugCompileClasspath
# 输出里不应出现 feature-detail / feature-profile
```
