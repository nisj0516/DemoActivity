# GitHub 动效来源

本仓库不能在 GitHub 上替你 fork 别人的项目（当前环境的 `gh` 只读）。做法是：检索高星 / 对口的动效仓库，把效果收进同一个 Compose 目录，并在每条 Demo 上标明出处。

优先 Kotlin + Compose；Java / XML 放在最后一组。

## 已整合进 App

| 仓库 | Stars 量级 | 用法 |
| --- | --- | --- |
| [skydoves/compose-animations](https://github.com/skydoves/compose-animations) | 270+ | Compose 基础 API、手势、粒子与共享元素思路 |
| [canopas/compose-animations-examples](https://github.com/canopas/compose-animations-examples) | 480+ | 加载器、心跳、涟漪、吃豆人、双弧 |
| [antonshilov/ComposeAnimations](https://github.com/antonshilov/ComposeAnimations) | 350+ | 滑动确认 |
| [nomanr/animate-compose](https://github.com/nomanr/animate-compose) | 170+ | CSS 风格预设（Bounce / Shake / Fade / Zoom…） |
| [fornewid/material-motion-compose](https://github.com/fornewid/material-motion-compose) | 660+ | Maven 依赖：Shared Axis / Fade Through |
| [airbnb/lottie-android](https://github.com/airbnb/lottie-android) | 35k+ | Maven 依赖：Lottie Compose；示例 JSON 来自官方 sample |
| [daimajia/AndroidViewAnimations](https://github.com/daimajia/AndroidViewAnimations) | 12k+ | Java/XML 入场效果对照（bounce / shake / fade / rotate / slide） |

## 检索时对照、未整库搬迁

这些项目体积大、或定位是完整 App / 多平台库，适合继续阅读，而不是全部复制进本 Demo。

| 仓库 | 说明 |
| --- | --- |
| [Gurupreet/ComposeCookBook](https://github.com/Gurupreet/ComposeCookBook) | 大型 Compose 组件与动效食谱 |
| [skydoves/Orbital](https://github.com/skydoves/Orbital) | 共享元素 / 动态过渡库 |
| [sagar-viradiya/koreography](https://github.com/sagar-viradiya/koreography) | 用 Kotlin DSL 编排底层 Animation API |
| [wasabeef/recyclerview-animators](https://github.com/wasabeef/recyclerview-animators) | RecyclerView ItemAnimator（Java/Kotlin） |
| [Yalantis/Context-Menu.Android](https://github.com/Yalantis/Context-Menu.Android) | 经典 XML 上下文菜单动效 |
| [oianmol/ComposeAnimationsPlayground](https://github.com/oianmol/ComposeAnimationsPlayground) | Compose 动效操场 |
| [griddynamics-archive/compose-animation-examples](https://github.com/griddynamics-archive/compose-animation-examples) | Loading / Enter / Exit / Fade 等分类示例 |

上游许可证以各仓库为准（多为 Apache-2.0 / MIT）。本目录中的 Demo 代码为重新实现，仅用于学习对照。
