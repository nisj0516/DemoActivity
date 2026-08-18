# 动效合集 DemoActivity

Kotlin + Jetpack Compose 为主的 Android 动效目录。从 GitHub 上检索、对照了一批开源动效项目，把常见效果收进同一个 App：点首页条目即可预览。

Java / XML 作为补充：tween、`ObjectAnimator`、`AnimatedVectorDrawable`，以及独立的 `XmlShowcaseActivity`。

## 怎么跑

1. Android Studio 打开本仓库（Giraffe / Koala 或更新，JDK 17）。
2. Sync Gradle，连接设备或模拟器。
3. 运行 `app`。

命令行（已安装 Android SDK）：

```bash
./gradlew :app:assembleDebug
```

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
