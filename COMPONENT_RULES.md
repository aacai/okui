# 组件规范对齐规则（AI 执行契约）

> 本文是 `AGENTS.md` 的执行细则。以后让我（或任何 AI）新增、重构、补齐、对齐组件时，先读本文，再动手。  
> `AGENTS.md` = 架构总纲；`COMPONENT_RULES.md` = 怎么做；`checklist.md` = 做到哪了；`miuix/` = 对齐基线。

---

## 1. 文件优先级（冲突时从上到下）

1. `AGENTS.md`：不可违反的架构约束。
2. `COMPONENT_RULES.md`（本文）：默认执行方式。
3. `checklist.md`：当前覆盖状态与待办，改完必须同步。
4. `miuix/` 源码：控件清单与实现范式的参考基线，不是逐字复制对象。
5. 用户当次明确指令：优先级最高，但要说明偏离了哪条规则。

---

## 2. 一句话原则

**能力写进 `applewidgets-ui`，皮肤只换 `Colors`/`TextStyles`/`ComponentStyles` 三类令牌；组件不写死颜色/形状/尺寸，不重造行布局，不跳过平台能力判断。**

---

## 3. 新增或改动组件时的硬规则

### 3.1 源码位置

- [必须] 通用控件放 `applewidgets-ui/src/commonMain/kotlin/zhiqiu/applewidgets/kmp/{basic,layout,overlay}`。
- [必须] 设置行放 `preference/`，且委托 `BasicComponent`。
- [必须] macOS 专用密度/布局放 `macos/`。
- [禁止] 在 `oink/` 复制一份带完整动画/状态机的同名组件。
- [必须] 平台专有能力走 `platform/AppleCapabilities`、`AppleSystemBridge` 的 `expect/actual`；`commonMain` 不出现 `android.*`、`UIKit`、`AppKit`、`java.awt` 等。

### 3.2 参数顺序（无例外）

```kotlin
@Composable
fun ComponentName(
    // 1. 必需功能参数，回调优先；可空回调也放这里
    onValueChange: (Float) -> Unit,
    // 2. Modifier
    modifier: Modifier = Modifier,
    // 3. Boolean
    enabled: Boolean = true,
    // 4. 视觉参数，来自 XxxDefaults
    colors: XxxColors = XxxDefaults.colors(),
    shape: Shape? = null,
    minHeight: Dp? = null,
    // 5. content 永远最后
    content: @Composable () -> Unit,
)
```

- [必须] `content` 是最后一个参数。
- [必须] 调用点一律使用具名参数，避免 positional 调用掩盖顺序问题。
- [必须] 薄包装（只做转发/委托）加 `@NonRestartableComposable`。
- [必须] 长生命周期闭包里的回调用 `rememberUpdatedState`。

### 3.3 Defaults + Colors

- [必须] 尺寸常量写在 `object XxxDefaults` 里，用 `val`。
- [必须] 颜色工厂是 `@Composable fun xxxColors(...): XxxColors`。
- [必须] 颜色容器是 `@Immutable data class XxxColors`。
- [必须] 状态取色优先 `@Stable fun color(enabled: Boolean): Color`。
- [必须] 组件主文件里同时放主 Composable + Defaults + Colors + 私有 helper；不要按功能拆成多个零散文件。
- [禁止] 组件体里出现 `Color(0x...)`、`Color.White`、`RoundedCornerShape(6.dp)`、`height(44.dp)` 这类字面量。

### 3.4 令牌使用映射

| 场景 | 用法 |
|---|---|
| 强调色/禁用色/前景色 | `AppleWidgetsTheme.colorScheme.accent/label/secondaryLabel/tertiaryLabel/fill/...` |
| 文本样式 | `AppleWidgetsTheme.textStyles.headline/body/footnote/caption1/...` |
| 圆角/控件高度/控件尺寸 | `AppleWidgetsTheme.componentStyles.*` |
| 需要调用方覆盖样式 | `shape: Shape? = null`、`minHeight: Dp? = null`，null 表示走主题 |
| 透明色 | 从语义色派生，例如 `colors.containerColor.copy(alpha = 0f)`，不写 `Color.Transparent` |
| Oink 覆盖 | 在 `OinkComponentStyles` 里覆盖对应令牌，不改组件实现 |

**允许的字面量例外**（必须在规则文档或代码注释里说明理由）：

- `theme/Colors.kt`、`theme/ComponentStyles.kt`、`theme/TextStyles.kt` 中的令牌定义本身。
- macOS 交通灯的系统品牌色（红/黄/绿），属于平台语义常量；`TitleBar.TrafficLights` KDoc 已注明例外原因。
- 颜色选择器 / 调色板中展示的真实色值，属于数据而不是视觉令牌；但必须集中在 `XxxDefaults` 的调色板数据里。
- `LiquidGlass` 的黑白高光/阴影属于材质物理常量；若后续新增玻璃语义令牌，需同步迁移。
- `@Immutable data class XxxColors(...)` 中仅用于表达“无边框/透明背景”的结构性默认值，允许 `Color.Transparent`；组件体内必须通过 `@Composable` 工厂从语义色派生。
- `0f`、`1f`、`0.5f` 等纯数学比例与坐标，不是视觉令牌。
- `Spacer(Modifier.width(x.dp) / height(x.dp))` 属于内容排版节奏，不算控件尺寸令牌。

**当前扫描口径**：`Color(...)`、`RoundedCornerShape(数字.dp)`、`.height/width/size(数字.dp)`。  
`borderWidth`、`shadow` 高度、`widthIn` 约束与 Sidebar 默认宽度参数尚未纳入令牌化范围，属于已知欠账，不要据此声称“全部视觉数值已清零”。

### 3.5 Preference 专用

- [必须] 7 个原有 Preference + `RangeSliderPreference` 全部基于 `BasicComponent`。
- [必须] 控件放 `endActions` 或 `startAction`，范围/滑块类放 `bottomAction`。
- [必须] 行点击与子控件点击走同一条回调链：触发触觉、调用 `rememberUpdatedState` 包装后的最新回调。
- [禁止] 行点击直接 `onCheckedChange(!checked)` 绕过子控件触觉。

### 3.6 Toggle 触觉与语义

- [必须] `Switch`/`Checkbox`/`RadioButton`/`ToggleButton`/`macos.RadioButton`/`macos.RadioGroup` 在**点击回调**里调 `performToggleHaptic`。
- [禁止] 监听 state 变化触发触觉。
- [必须] 设置正确 `Role`：`Role.Switch`、`Role.Checkbox`、`Role.RadioButton`。

### 3.7 浮层与跨平台

- [必须] 对话框/弹层统一走 `PlatformDialogOverlay`、`PlatformAnchoredPopup`。
- [必须] `AppleCapabilities.windowOverlay == false` 时退化为全屏遮罩，不硬崩。
- [必须] blur/系统菜单栏等能力未就绪时做视觉降级（半透明/占位），不调用平台专有 API。

### 3.8 皮肤换实现（Oink）

- [必须] 需要换肤的控件定义 `XxxParams` + `LocalXxxImpl`，组件体第一件事查槽。
- [必须] Oink 侧只写薄适配函数：`XxxParams` → `OinkXxx`，并在 `oink/theme/OinkOverrides.kt:ProvideOinkComponents` 注入。
- [必须] 新增槽时同步更新 `AGENTS.md` 的覆盖清单和 `OinkOverrides.kt`。
- [必须] 皮肤侧同名控件必须对齐组件库同名控件的基础属性（如 `Text` 的 `fontWeight`/`fontSize`/`minLines`/`onTextLayout`、`Button` 的 `shape`/`minWidth`/`minHeight`、`Switch` 的可空回调、`TextField` 的 `readOnly`/`textStyle`）；差异只能体现在默认值和令牌，不能体现在“有没有这个参数”。
- [禁止] 在 Oink 侧复制动画、状态机、手势逻辑；这些属于 `applewidgets-ui` 能力层。
- [当前欠账] Oink 除 `OinkButton`/`OinkIconButton` 外仍大量自实现，后续按本条逐步收敛。

### 3.9 Gallery

- [必须] 每个公开控件配 `shared/src/commonMain/kotlin/zhiqiu/app/component/{Name}Section.kt`。
- [必须] 在 `shared/.../App.kt` 注册 Section。
- [必须] Section 展示默认态、变体、disabled 三态；状态用 `remember` 持有，不能只放静态样例。
- [禁止] 新增控件只写源码不写 Gallery。

### 3.10 测试

- [必须] 新增状态机/宿主/降级逻辑时，至少加一个 `commonTest` 覆盖纯逻辑。
- [必须] 交互与降级用 `desktopTest`（`compose.ui.test`），参考 miuix 的 `testTag + onNodeWithTag + mainClock.advanceTimeBy`。
- [说明] `applewidgets-ui` 已建立 `commonTest` 基线（24 个状态机测试，`jvmTest` 通过）；`oink` 与 UI 交互测试仍属欠账，新增状态机/降级逻辑应继续补 `commonTest`。

### 3.11 编译与验收

- [必须] 每次改动后执行：

```bash
./gradlew :applewidgets-ui:compileKotlinJvm :oink:compileKotlinJvm :shared:compileKotlinJvm
./gradlew :applewidgets-ui:compileKotlinIosArm64 :oink:compileKotlinIosArm64
```

- [必须] 目标：BUILD SUCCESSFUL 且 0 warning。
- [必须] Desktop 目视确认默认态/变体/disabled。
- [必须] 更新 `checklist.md` 的控件清单、规范检查、验收记录。

---

## 4. 规范对齐执行流程（按这个顺序做）

1. **读**：`AGENTS.md` → `COMPONENT_RULES.md` → `checklist.md` → 相关 miuix 模块。
2. **扫**：搜索 `Color(0x`、`Color.White`、`RoundedCornerShape(<数字>.dp)`、`.height(<数字>.dp)`、`@Composable\nfun`、参数顺序、触觉调用点。
3. **列**：把问题写成“文件 + 行号 + 具体代码 + 对应规则”，先落 `checklist.md`，不要边扫边改。
4. **改**：每批只改一类问题；优先顺序：触觉 → 参数顺序 → 令牌 → Gallery → 控件缺口 → 大工程。
5. **同步调用点**：改公开 API 参数顺序后，全局搜索具名/位置调用并修正。
6. **编译**：JVM 三模块 + iOS arm64 两模块，必须 0 warning。
7. **回填**：`checklist.md` 中把已完成项标为 `[已完成]`，未完成项保留并写清原因。
8. **提交**：中文简短说明意图，例如 `规范化：Toggle 触觉与 Preference 参数顺序对齐`。

---

## 5. 验收判定表

| 检查项 | 判定 |
|---|---|
| 参数顺序 | 回调 → `modifier` → `enabled` → 视觉 → `content`；调用点全具名 |
| 令牌 | 组件主文件无硬编码色值/圆角/高度；透明色由语义色派生 |
| Preference | 100% 基于 `BasicComponent`；100% `@NonRestartableComposable`；行点击有触觉 |
| Toggle | 100% 点击回调内 `performToggleHaptic`；`Role` 正确 |
| 浮层 | 100% 走 `PlatformDialogOverlay`/`PlatformAnchoredPopup` |
| Oink | 新槽 100% 注入；皮肤侧无复制的状态机/动画 |
| Gallery | 每个新控件有 Section 且主页可见；三态可见 |
| 测试 | 新增状态机/降级逻辑有 `commonTest` 或 `desktopTest` |
| 编译 | 两条 Gradle 命令均成功，0 warning |
| 账本 | `checklist.md` 已同步 |

---

## 6. 给 AI 的提示词模板（直接复制）

```text
先读 AGENTS.md、COMPONENT_RULES.md、checklist.md，再按 miuix 做法对齐。
本次任务：<写具体控件或问题>。
执行 COMPONENT_RULES.md 第 3 节全部硬规则；
按第 4 节流程：先扫描列清单，再改代码，再同步调用点与 Gallery；
完成后跑第 3.11 节两条 Gradle 命令，要求 0 warning；
最后更新 checklist.md 的清单、规范检查与验收记录。
不要修改用户未要求的文件，不要复制 Oink 状态机实现。
```

---

## 7. 当前状态快照（以 `checklist.md` 为准）

- [已完成] 8 个 Preference + `Alert` + `ToggleButton` + `ScaffoldOverlayHost` 参数顺序。
- [已完成] Toggle 触觉补齐；2 条 Oink 警告清理。
- [已完成] `RangeSliderPreference`、`ScrollBar`、`SnackbarHost`、`RichTooltipBox`、`TopAppBar`/`SmallTopAppBar`、`CascadingListPopup`、`ContentUnavailableView`、`FloatingNavigationBar`、`TabRowStyle.Contoured` + Gallery。
- [已完成] `ComponentStyles` 74 个令牌、`Colors` 28 个语义色；basic/layout/overlay/macos 全量收口。
- [已完成] 按当前扫描口径，允许例外外硬编码为 0；例外见第 3.4 节。`borderWidth`/`shadow`/`widthIn`/默认宽度未纳入，属已知欠账。
- [已完成] 轻量导航运行时 `NavEntry`/`NavBackStack`/`NavController`/`NavDisplay` + Gallery；51 个 Section 覆盖绝大多数公开控件。
- [已完成] `commonTest` 基线 24 个测试，`jvmTest` 通过。
- [部分] Oink 薄委托已覆盖 `OinkButton`/`OinkIconButton`/`OinkEmptyState`，其余仍待收敛；`oink`/UI 交互测试扩面、预测返回/展开转场、blur/material/squircle/baseline profile/window 未做。

> 本文随规则变化更新；具体进度永远以 `checklist.md` 为准。
