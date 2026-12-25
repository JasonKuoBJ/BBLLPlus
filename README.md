<div align="center">

<img src="app/src/main/res/mipmap-nodpi/ic_launcher.png" width="160" alt="BBLL+" />

# BBLL+

面向 Android TV 的第三方哔哩哔哩客户端（基于 [BBLLTV v0.2.145](https://github.com/leowang-evo/BBLLTV) 持续优化）

为遥控器操作、稳定播放和大屏浏览持续优化。

![Android](https://img.shields.io/badge/Android-5.0%2B-3DDC84?logo=android&logoColor=white)
![Platform](https://img.shields.io/badge/Platform-Android%20TV-00BFEF)
[![License](https://img.shields.io/badge/License-MITNC--1.0-red)](LICENSE)

[下载安装](#下载安装) · [v0.2.152 更新内容](#v02152-更新内容) · [功能特色](#功能特色) · [界面预览](#界面预览) · [自行构建](#自行构建) · [反馈问题](https://github.com/JasonKuoBJ/BBLLPlus/issues)

</div>

> [!IMPORTANT]
> 本项目最初用于学习与研究。中国大陆地区的智能电视用户建议使用 [云视听小电视](https://app.bilibili.com/)。

BBLL+ 基于 [leowang-evo/BBLLTV](https://github.com/leowang-evo/BBLLTV)（源自 [xiaye13579/BBLL](https://github.com/xiaye13579/BBLL)）进行二次优化，默认包名为 `com.damon.bblab.standalone`，可与原版 `BBLLTV` 共存安装、数据互不影响。

## v0.2.152 更新内容

- **播放完毕后行为设置**：视频页面右侧设置菜单新增「播放完毕后」选项，支持选择 **① 返回** 或 **② 显示带封面的选集列表**（多 P / 合集 / 番剧弹出 4 列带封面选集网格并默认落焦下一集；单集视频自动展开带封面的多行推荐列表）。
- **播放底栏按钮支持左右循环选择**：播放/暂停、点赞投币收藏、选集等按钮按左/右键到达首尾时支持循环切换。
- **中国大陆 GitHub 更新加速与多线路回退**：检查更新与安装包下载内置多条国内加速线路 + GitHub 直连自动回退，检测慢速/无效线路自动切换并实时显示下载速率。
- **全局高亮色升级为 B 站粉色（`#FB7299`）**：全应用焦点边框、按钮高亮、开关、播放进度条与底部极细进度条统一替换为 B 站品牌粉色。

## v0.2.151 更新内容

- **播放页右侧设置菜单新增开关**：在播放页面按菜单键呼出的右侧设置面板中新增「底部常驻进度条」与「右上角显示时间」两个开关，支持播放中实时切换生效并与全局设置同步保存。
- **扩大「更多视频」多行网格显示区域**：将推荐视频面板扩展为全屏半透明遮罩层，完整展示至少两行视频（1080P 下可完整显示两行并露出第三行提示继续下滑），同时调整顶部边距避免与右上角时钟重叠。

## v0.2.150 更新内容

- **播放底栏布局精简与调整**：点赞/投币/收藏按钮移至播放/暂停按钮紧右侧；移除底栏中的播放设置按钮，播放设置统一通过遥控器菜单键呼出。
- **防误触双击返回退出**：播放视频时（所有浮层隐藏状态下）按一次返回键提示「再按一次返回键退出播放」，2 秒内再次按返回键才退出播放。
- **常驻底部极细进度条 & 右上角 24 小时时钟**：播放设置中默认开启「显示底部常驻进度条」（屏幕最底部极细像素进度条）和「播放时右上角显示时间」（24 小时制小字号），均可按需在设置中关闭。
- **更多视频多行网格展示**：底栏展开时取消按方向下键快捷唤出更多视频，改由点击下箭头按钮打开，并以 4 列多行网格展示更多推荐视频（顶行按上键收起）。
- **主菜单栏循环选择**：主界面最左侧菜单栏支持上下循环切换（顶部按上跳到底部，底部按下跳回顶部）。
- **动态 UP 主首字母搜索**：动态页左侧 UP 主列表顶部新增「首字母筛选」入口，支持按拼音首字母 / A-Z / `#` 快速筛选关注的 UP 主。
- **快进 / 快退手势优化**：播放时单击左/右键固定快退/快进 **5 秒**，仅长按方向键时才线性加速快进/快退。

## v0.2.149 更新内容

- **播放底栏交互优化**：播放中（含按 OK 恢复播放或按下键呼出底栏）自动隐藏时间缩短至 **3 秒**，暂停状态下保持常驻；彻底消除底栏隐藏过程中的“半隐藏进度条”停顿现象。
- **按上键快捷隐藏**：底栏显示时支持两段式按上键隐藏（按钮行按上键 → 进度条 → 再按上键直接隐藏底栏；直播间无进度条时按上键直接隐藏）；“更多视频”推荐栏展开时按上键可直接收起。

## v0.2.148 更新内容

- **应用内直接下载更新**：检查更新不再跳转外部浏览器，支持直接在应用内带实时进度下载最新 APK 并唤起电视系统安装器；若电视系统限制应用内安装，仅在应用内给出提示。
- **修复部分直播间提示“请升级新版本app后观看”**：直播流升级至新版 `xlive/web-room/v2/index/getRoomPlayInfo` 接口（支持 `http_hls` fMP4/TS 与 `http_stream` FLV、AVC/HEVC，异常自动回退旧接口），并新增直播多线路失败自动切换。
- **修复视频退出后光标落回主列表的问题**：退出播放页返回动态页或各列表页时，焦点稳定恢复到刚才退出的视频卡片上，不再飘回主菜单栏或列表顶部。
- **图标细节打磨**：优化粉白图标右上角 `+` 徽章为粉色实心圆 + 白色隔断描边，对比更清晰。

## v0.2.147 更新内容

- **修复播放器返回键与 OK 暂停键偶发前几次无反应**：播放页前台焦点丢失时自动归还并转发遥控器按键；焦点停留在进度条时按 OK 键直接切换播放/暂停；改用 `isFullyVisible()` 消除控制栏淡出动画期漏键，并修复 `consumeBackKeyUp` 残留吞返回键的风险。
- **渐进式快进 / 快退优化**：方向左/右键采用渐进跨度（第 1 下 `5s` → 连续按依次加速 `10s → 15s → 30s`，停顿或换向后自动复位 `5s`），修复快退时间显示符号错误，并累加目标进度避免连按吞步。
- **修复记忆播放进度偶发失效**：新增按账号隔离的本地多视频进度表（LRU 保留 200 条，按 `aid:cid` 存储），从动态、搜索、推荐、收藏等任意入口重开看过一半的视频均可自动续播；同时补齐 B 站云端 `last_play_time` 跨设备续播，并在播放中每 10 秒自动落盘防丢进度。
- **版本号展示与检查更新**：关于应用页直接显示当前版本号，通用设置中的「检查更新」支持实时检测 `JasonKuoBJ/BBLLPlus` 最新 GitHub Release。
- **清爽粉白新图标**：更换为高安全边距的白底粉小电视图标与粉白电视横幅，避免圆角裁切遮挡 `+` 号。

## v0.2.146 更新内容

- **修复部分视频默认 HEVC 播放黑屏**：`HEVC` 编码匹配同时兼容 `hev*`、`hvc*`（如 `hvc1.1.6.L120.90`）及 `codecid == 12`，解决部分视频格式菜单缺失 HEVC 并误选电视不支持的 AV1 轨道导致黑屏的问题。
- **播放出错自动恢复**：播放器遇到网络/CDN 异常时自动切换 `backup_url` 备用线路；遇到视频/音频解码失败时自动按电视友好顺序降级（`HEVC → AVC → AV1`，音轨优先回退至标准 AAC）。
- **网络与流地址加固**：修复 `UserAgentPool` 生成畸形 User-Agent 的问题，过滤空白流地址并去重，规范 `Origin` 请求头。
- **修复动态页与主菜单栏遥控器长按焦点飘移**：长按上下键快速滚动动态视频网格、UP 主列表或左侧主菜单栏时，焦点不再逃逸到相邻区域，末行缺列也能平滑落焦。
- **品牌与默认配置优化**：应用更名为 **BBLL+** 并启用全新霓虹风格图标与电视横幅；默认启动页设为**动态**，默认画质 **1080P 60**、编码 **HEVC**，弹幕默认字号 **45**、显示区域 **1/4**；关于页新增本仓库地址。

## 下载安装

从 [GitHub Releases](https://github.com/JasonKuoBJ/BBLLPlus/releases) 下载最新版本 APK，也可以按下文自行构建。

1. 将 APK 下载并传输到电视或安卓电视盒子。
2. 在设备上允许对应安装来源，打开 APK 完成安装（包名 `com.damon.bblab.standalone`，与原版 `BBLLTV` 互不冲突）。
3. 启动 **BBLL+**；需要使用动态、收藏、历史等账号功能时，按应用提示扫码登录。

应用内更新源尚未配置，后续更新请查看 Releases。覆盖安装需要保持相同包名与签名；自行编译的安装包与下载包是否兼容，取决于所用的构建及签名配置。

## 功能特色

| 功能 | 说明 |
| --- | --- |
| 大屏浏览 | 推荐、热门、分区排行，以及番剧和影视索引；适配遥控器焦点与长列表浏览。 |
| 搜索与动态 | 搜索视频、直播及用户，查看关注动态和 UP 主视频。 |
| 视频与剧集 | 视频播放、多 P 选集、番剧选集、上一集/下一集、互动视频分支与续播设置。 |
| 直播 | 推荐直播、分区浏览、直播间播放和可用画质选择。 |
| 播放设置 | 画质、编码、音轨、倍速、画面比例、字幕和弹幕设置。 |
| 账号功能 | 扫码登录、历史、收藏、追番、追剧和稍后观看。 |
| 电视操作 | 内容区返回顶部选项卡、详情返回保留浏览位置、播放菜单逐层返回。 |
| 偏好设置 | 播放与弹幕偏好、主题、封面质量、缓存管理，以及统一的电视选项弹窗。 |

可用内容、清晰度和音轨取决于账号权益、服务端返回及设备解码能力。

## 界面预览

### 首页与遥控器导航

[![首页与遥控器导航](docs/screenshots/home.png)](docs/screenshots/home.png)

### 浏览与播放

| 分区与排行榜 | 直播推荐 |
| --- | --- |
| [![分区与排行榜](docs/screenshots/category.png)](docs/screenshots/category.png) | [![直播推荐](docs/screenshots/live.png)](docs/screenshots/live.png) |

| 影视索引 | 视频播放与控制区 |
| --- | --- |
| [![影视索引](docs/screenshots/catalog.png)](docs/screenshots/catalog.png) | [![视频播放与控制区](docs/screenshots/player.png)](docs/screenshots/player.png) |

### 播放偏好与应用设置

| 播放器设置面板 | 播放偏好 |
| --- | --- |
| [![播放器设置面板](docs/screenshots/player-settings.png)](docs/screenshots/player-settings.png) | [![播放偏好](docs/screenshots/settings-play.png)](docs/screenshots/settings-play.png) |

| 弹幕偏好 | 关于应用 |
| --- | --- |
| [![弹幕偏好](docs/screenshots/settings-danmaku.png)](docs/screenshots/settings-danmaku.png) | [![关于应用](docs/screenshots/about.png)](docs/screenshots/about.png) |

点击图片可查看大图。截图来自实际运行界面，账号入口、本机“继续观看”和直播关注列表等个人信息已遮盖；未展示个人动态、收藏、历史、登录二维码或设备信息页面。内容及可用选项可能随版本、账号和平台接口变化。

## 遥控器操作

| 按键 | 操作 |
| --- | --- |
| 方向键 | 移动焦点、选择栏目或浏览列表。 |
| 确认键 | 打开内容、执行当前按钮或选择设置项。 |
| 返回键 | 关闭当前菜单或返回上一层。 |
| 首页内容区按返回 | 先回到当前顶部选项卡；已在顶部时，再按返回才进入退出确认。 |
| 播放时按返回 | 依次退出设置子菜单、设置面板、控制区和播放页。 |

以遥控器操作为主，鼠标或触屏可辅助使用。

## 兼容性

- 最低系统要求：**Android 5.0（API 21）**；这是构建声明，低版本实际兼容情况仍需在对应设备验证。
- 主要面向 Android TV、安卓智能电视和电视盒子。
- APK 包含 `armeabi-v7a`、`arm64-v8a`、`x86` 和 `x86_64` 原生库，兼顾 32 位电视系统与模拟器。
- 已有 Android 11 的 32 位雷鸟电视和 Android 16 模拟器验证记录；各版本的测试范围见[开发与验证说明](docs/DEVELOPMENT.md)。
- 日常使用不需要 Root。

## 常见问题

**为什么会员内容或高画质无法播放？**

BBLL+ 使用当前账号可获得的播放权限，不额外解锁会员、付费或地区受限内容。高分辨率、HDR、杜比和特定音轨还需要设备支持对应的解码及输出能力。

**出现“受到神秘力量干扰，请稍后再试”或请求受限怎么办？**

这类提示可能来自平台的请求限制或验证要求。可先在官方客户端确认同一账号、同一内容能否正常播放，再按应用提示完成登录或验证，稍后重试。官方端可播放，也不代表第三方客户端的接口请求一定会被放行；反馈时请附上具体错误码和复现步骤。

**电视处理器是 64 位，为什么系统仍需要 32 位支持？**

应用使用的架构由 Android 系统提供的 ABI 决定。64 位处理器也可能运行 32 位系统，本项目包含 `armeabi-v7a` 支持。

## 技术栈

- **界面与业务**：Java、AndroidX、RecyclerView、ViewPager2。
- **视频与弹幕**：Media3（ExoPlayer）、AkDanmaku。
- **网络与数据**：Retrofit、OkHttp、Gson、Protobuf Lite、RxJava。
- **图片与登录**：Glide、ZXing。

## 自行构建

环境要求：**JDK 21、Python 3、Android SDK Platform 36 和 Build Tools 36.0.0**。设置 `JAVA_HOME` 与 `ANDROID_HOME` 后，在项目根目录执行：

```sh
python3 tools/run_gradle.py :app:assembleDebug
```

输出：`app/build/outputs/apk/debug/app-debug.apk`。

脚本使用本机可用的 Gradle 9.5.0，或项目附带的 Gradle Wrapper。首次构建需要联网下载依赖，来源包括 Google Maven、Maven Central 和受限定的 JitPack 仓库。

需要非调试构建时：

```sh
python3 tools/run_gradle.py :app:assembleBenchmark
```

输出：`app/build/outputs/apk/benchmark/app-benchmark.apk`。该构建关闭调试，使用本机调试签名；若存在此前的本地验证密钥则沿用。它不等同于正式发布签名。

默认包名为 `com.damon.bblab.standalone`。仓库不包含签名私钥，首次构建会使用本机自动生成的调试密钥；已有本地验证密钥时可继续沿用，密钥不会被提交。正式分发需要自行配置并妥善保管发布密钥。构建参数、验证包覆盖安装、源码结构和测试命令见[开发文档](docs/DEVELOPMENT.md)。

## 反馈问题

欢迎通过 [Issues](https://github.com/leowang-evo/BBLLTV/issues) 提交问题或建议。反馈时尽量提供：

- 应用版本、设备型号和 Android 版本。
- 进入问题页面的步骤、预期行为和实际结果。
- 错误提示或错误码；播放问题可附公开视频链接。
- 必要的截图或日志，并隐去账号凭据、Cookie、Token 和登录二维码。

代码改进也欢迎通过 Pull Request 提交；修改前可先查看[项目来源与许可](#项目来源与许可)及开发文档。

## 致谢

- [leowang-evo/BBLLTV](https://github.com/leowang-evo/BBLLTV)：本定制版的直接上游项目，感谢其开源维护与电视端适配。
- [xiaye13579/BBLL](https://github.com/xiaye13579/BBLL)：原项目的功能与大屏交互设计来源，感谢原作者的工作。
- AndroidX、Media3、AkDanmaku、Glide、OkHttp、Retrofit、RxJava、ZXing、PersistentCookieJar、ASimpleCache 等项目：提供播放器、界面、网络、弹幕与缓存组件。具体版本见[应用依赖](app/build.gradle)、[网络依赖](network/build.gradle)和[数据模型依赖](domain/build.gradle)。
- 提供设备测试、复现步骤和使用反馈的用户。

## 项目来源与许可

BBLL+（及上游 BBLLTV）有权按本条款授权的内容采用 [MIT + NO CLAUDE License（MITNC-1.0）](LICENSE)，许可证标识符为 `LicenseRef-MITNC-1.0`。

本项目包含基于 BBLL 恢复或重新实现的业务代码。涉及 BBLL 权利的部分仍受其适用授权约束。

第三方依赖及上游源码遵循各自许可证。ASimpleCache 的来源和许可记录见 [provenance.json](vendor/asimplecache/provenance.json) 与 [LICENSE](vendor/asimplecache/LICENSE)。图标原图及生成记录见[品牌资源说明](docs/BRANDING-144.md)。

BBLL+ 与哔哩哔哩、BBLL 及 BBLLTV 原作者没有官方隶属关系。视频、账号及互动数据来自哔哩哔哩，使用时请遵守平台规则与内容授权。
