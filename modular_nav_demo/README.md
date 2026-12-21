# Modular Nav Demo

方案一：由 `:app` 组装回调。

`:feature_a` 和 `:feature_b` 互不依赖。Feature A 点击订单时只调用 `AppNavigator.openFeatureB()`，真正 `startActivity(FeatureBActivity)` 的代码写在 `:app` 的 `DemoApp` 里。

```
:feature_a  -->  :core  <--  :feature_b
                  ^
                  |
                 :app  -->  :feature_a
                   |
                   +----->  :feature_b
```

## Run

```bash
./gradlew :app:installDebug
adb shell am start -n com.example.modularnav/com.example.modularnav.featurea.FeatureAActivity
```
