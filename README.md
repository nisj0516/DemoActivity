# 动效合集 DemoActivity

Kotlin + Jetpack Compose 为主的 Android 动效目录。从 GitHub 上检索、对照了一批开源动效项目，把常见效果收进同一个 App：点首页条目即可预览。

Java / XML 作为补充：tween、`ObjectAnimator`、`AnimatedVectorDrawable`，以及独立的 `XmlShowcaseActivity`。

## 怎么跑

推荐在 Android Studio 里直接 Run `app`（JDK 17，模拟器建议 Android 12 / API 31 以上，模糊效果才完整）。

不要用 Windows 双击 APK。雷电 / MuMu / 夜神里出现 **错误码 -2**，一般是安装器解析失败：文件不完整，或不要走模拟器自带商店式安装。用 adb：

```bat
adb devices
adb -s <设备序列号> install -r -t "C:\Users\admin\Downloads\DemoActivity-sideload.apk"
```

两台模拟器各执行一次，序列号以 `adb devices` 为准。雷电 / MuMu 请用它们自己目录里的 `adb.exe`。APK 大约 20MB，只有几 KB 就是下错了。

## 目录里有什么

| 分组 | 内容 |
| --- | --- |
| Compose 基础 API | 展开、进出场、颜色、弹簧 FAB、计数器、Crossfade、心跳、Spinner、拖拽回弹、缓动对比、共享边界、3D 翻转 |
| 加载器 / Canvas | 涟漪、吃豆人、三点弹跳、双圆呼吸、时钟、双弧旋转 |
| 手势 | 滑动卡片、滑动确认、径向菜单 |
| 粒子与场域 | 彩屑、波形场 |
| 高级效果 | 水波纹高度场、粒子喷泉/雪/火星、高斯模糊与毛玻璃、Metaball 液滴 |
| 系统级特效 | 拟液态光感、渐变模糊、控件模糊、弹框模糊+阴影、灵动岛、景深、应用进出、下拉 Q 弹、多媒体光感 |
| 预设 | Bounce / Shake / Pulse / Fade / Zoom / Flip / RubberBand |
| 第三方库 | [Lottie Compose](https://github.com/airbnb/lottie-android)、[Material Motion Compose](https://github.com/fornewid/material-motion-compose) |
| Java / XML | `res/anim`、`res/animator`、AVD |

条目都标注了对照的 GitHub 仓库。实现是为本 Demo 重写的 Compose 代码，不是把整个上游仓库嵌进来。完整来源列表见 [SOURCES.md](SOURCES.md)。

## 技术栈

- Kotlin 2.0、Jetpack Compose（BOM 2024.12）、Material 3
- Navigation Compose
- `com.airbnb.android:lottie-compose`
- `io.github.fornewid:material-motion-compose-core`
- Java `AppCompatActivity` + ViewBinding 做 XML 演示
