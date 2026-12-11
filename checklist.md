# AppleWidgets / Oink 组件对齐 Checklist（miuix 基线）

> 更新日期：2026-12-02  
> 范围：`applewidgets-ui/`、`oink/`、`shared/` Demo、仓库内 `miuix/` 源码  
> 依据：`AGENTS.md`、miuix 源码、全量代码扫描、Gradle 实际编译结果  
> 本文用途：回答“iOS 组件做齐了吗 / 做对了吗 / Oink 组件怎么样”，并给出按 miuix 做法继续补齐的可执行清单。  
> 2026-12-02 已完成两批补齐：触觉、参数顺序、注解、警告、4 个缺失控件及 Gallery、主要控件令牌收口；并新增 `COMPONENT_RULES.md` 作为 AI 执行契约，`AGENTS.md` 已建立入口。未完成项继续保留在清单中。

---

## 0. 结论速览

| 问题 | 结论 | 证据 |
|---|---|---|
| iOS 基础控件齐了吗 | **多批缺口已补齐，仍未 100% 对齐 miuix** | 已新增 `RangeSliderPreference`、`ScrollBar`、`SnackbarHost`、`RichTooltipBox`、`TopAppBar`/`SmallTopAppBar`、`CascadingListPopup`、`ContentUnavailableView`、`FloatingNavigationBar`、`TabRowStyle.Contoured`、轻量导航运行时 `NavDisplay`/`NavController`/`NavBackStack`；仍缺预测返回、blur/material 原语、squircle 等 |
| iOS 组件做对了吗 | **架构方向对，当前扫描口径内规范债已清完** | 8/8 Preference 参数顺序、Toggle 触觉、颜色/形状/尺寸令牌已对齐；`ComponentStyles` 74 个令牌、`Colors` 28 个语义色；仅剩规则允许例外；`borderWidth`/`shadow`/`widthIn`/默认宽度未纳入本轮口径 |
| Oink 组件怎么样 | **槽位覆盖完整，实现策略仍偏离约定** | `OinkOverrides.kt:75-99` 覆盖全部 19 个槽；但 109 个公开 Composable 中组件层仍只有 `OinkButton`/`OinkIconButton`/`OinkEmptyState` 是薄委托，其余大量自绘/自建状态机 |
| 能编译吗 | **能，0 warning** | JVM 三模块与 iOS arm64 两模块均 BUILD SUCCESSFUL；原 `OinkAvatar.kt:189`、`OinkNav.kt:89` 警告已修 |
| 测试够吗 | **基线已扩，仍不够** | `applewidgets-ui` 4 个 `commonTest` 文件共 24 个测试（含导航栈/控制器），`jvmTest` 通过；`oink/src` 仍 0 测试，`shared` 5 个占位测试；miuix 库模块约 100 个测试文件 |

一句话判断：**控件缺口与规范债已清完，测试基线已建立；剩余重点转向 Oink 薄委托收敛、测试扩面与 P2 大工程。**

---

## 1. 对齐基线：miuix 的做法

### 1.1 miuix 模块划分

| 模块 | 职责 | 本项目对应/现状 |
|---|---|---|
| `miuix-core` | 图标与通用工具 | 未单独拆模块；`applewidgets-ui` 单模块承载全部 |
| `miuix-ui` | 主控件库 | 对应 `applewidgets-ui/basic` + `layout` + `overlay` + `macos` |
| `miuix-preference` | 基于 `BasicComponent` 的设置行 | 对应 `applewidgets-ui/preference`（8 个文件） |
| `miuix-material` | 玻璃材质、Shape、Overlays、EdgeStroke、RuntimeShader | 部分对应 `applewidgets-ui/liquid`、`shape`；原语层缺失 |
| `miuix-blur` | Backdrop 模糊原语 | 依赖 `backdrop:2.0.1` 做了视觉层，但没有独立能力与降级体系 |
| `miuix-glass` | 玻璃化控件族 | 部分对应 `applewidgets-ui/liquid`（`LiquidGlass*`） |
| `miuix-squircle` | 超椭圆圆角 + SDF 烘焙 | 对应 `shape/ContinuousCorner.kt` 与 `oink/theme/OinkShape.kt`，但只是近似，无 SDF |
| `miuix-icons-symbol` | 可变字体符号图标 | 缺失 |
| `miuix-nav` | 自研导航运行时 + 预测返回 + 展开转场 | 已有 `nav/` 轻量运行时（`NavEntry`/`NavBackStack`/`NavController`/`NavDisplay`）；预测返回与展开转场未做 |
| `miuix-window` | Desktop 窗口/标题栏系统能力（desktop only） | 仅有 `macos/TitleBar.kt` UI 封装，无窗口能力 |
| `example/*`、`docs:demo` | Gallery / 单控件演示 | 对应 `shared/App.kt` + `component/*Section.kt`（51 个 Section） |

### 1.2 miuix 的关键实现模式（本项目应逐条对齐）

| 模式 | miuix 证据 | 本项目做法 | 状态 |
|---|---|---|---|
| 单主题入口 + 语义色令牌 | `miuix-ui/.../theme/MiuixTheme.kt:24-54,64-91`；`Colors.kt:67-120` | `AppleWidgetsTheme.kt:23-65` 提供 `Colors`/`TextStyles`/`ComponentStyles`/`Indication` | [通过] 结构对齐 |
| Defaults + Colors 成对 | 34 个 `object XxxDefaults` + `XxxColors`，如 `Button.kt:152`、`Switch.kt:259` | 27 个 `*Defaults` + 多个 `*Colors`，多数同文件 | [部分] 数量接近，但实现内仍有硬编码 |
| 行原语 + Preference | `miuix-ui/.../basic/Component.kt:41-61`；`miuix-preference/.../SwitchPreference.kt:44-80` | `basic/BasicComponent.kt`；`preference/` 8/8 基于它 | [通过] 分层对齐 |
| 动效集中管理 | `miuix-ui/.../anim/MiuixEasing.kt:19-26`；`miuix-glass/.../GlassMotion.kt:18-69` | `theme/Motion.kt`；`OinkMotion` 转发 | [通过] 能力层对齐 |
| 平台能力探测 + 降级 | `miuix-squircle/.../LocalSquircleEnabled.kt:12-27`；`DynamicColors.kt:8-9` | `platform/Capabilities.kt`、`Haptics.kt`、`SafeInsets.kt`、`PlatformOverlay.kt` | [通过] commonMain 无平台专有 API |
| Gallery 单一注册表 | `docs/demo/.../Demo.kt:40-114` 约 72 项 | `shared/App.kt` 注册 51 个 Section | [部分] 数量与粒度不足 |
| 测试体系 | commonTest 约 22 + desktopTest 约 80 | 库模块 0 个测试 | [缺失] |

---

## 2. 实现方式清单（本项目实际用了哪些写法）

标签说明：

- `T`：读 `AppleWidgetsTheme.colorScheme/textStyles/componentStyles`
- `DC`：有 `XxxDefaults` + `XxxColors`（尺寸 `val`，颜色 `@Composable` 工厂）
- `PS`：`XxxParams` + `LocalXxxImpl` 皮肤替换槽
- `BC`：委托 `BasicComponent` 的行组件
- `NR`：`@NonRestartableComposable`
- `CAP`：使用平台能力/降级
- `ST`：内置状态机或动画能力
- `O`：Oink 主题下会被覆盖

### 2.1 `applewidgets-ui/basic`（独立控件，51 个文件）

| 控件（文件） | 实现标签 | 说明 |
|---|---|---|
| `BasicComponent.kt` | T / DC | 行原语：`title/summary/startAction/endActions/bottomAction`，Preference 基座 |
| `Button.kt`、`ButtonStateGlyphs.kt` | T / DC / ST | `ButtonStyle`（Neutral/Filled/Tinted/Bordered/Plain/Inverted/Destructive）+ `ButtonState`（Idle/Loading/Success/Error），状态字形集中实现 |
| `Switch.kt` | T / DC / PS / ST / O | `animateColorAsState` + `animateDpAsState`，点击回调内 `performToggleHaptic`；`LocalSwitchImpl` |
| `Checkbox.kt` | T / DC / PS / O | `LocalCheckboxImpl`；当前未补触觉 |
| `RadioButton.kt` | T / DC / PS / O | `LocalRadioButtonImpl`；当前未补触觉 |
| `Slider.kt`、`RangeSlider.kt` | T / ST；Slider 为 PS/O | 拖拽/取值范围状态；`RangeSlider` 无替换槽 |
| `TextField.kt`、`SecureField.kt`、`TextEditor.kt` | T / DC；TextField 为 PS/O | `LocalTextFieldImpl` 只覆盖 TextField |
| `SearchBar.kt` | T / PS / O | `LocalSearchBarImpl` |
| `Card.kt` | T / DC / PS / O | `LocalCardImpl` 带 content 参数 |
| `Badge.kt` | T / PS / O | `LocalBadgeImpl`，`count` 转 `"99+"`/dot 由皮肤适配 |
| `Chip.kt`、`Avatar.kt`、`Label.kt`、`SmallTitle.kt`、`Text.kt`、`Separator.kt`、`Surface.kt`、`GlassSurface.kt` | T / DC（部分） | 基础展示控件 |
| `SegmentedControl.kt`、`TabRow.kt` | T / ST / PS / O | 分段与页签状态；TabRow 新增 `TabRowStyle.Contoured` 变体，`TabRowParams` 同步 style |
| `ProgressView.kt`（`ProgressView`/`LinearProgressView`）、`Gauge.kt`（`CircularProgressView`/`Gauge`） | T / DC / PS / O | 两个进度控件有槽，Gauge 无槽 |
| `Stepper.kt` | T / PS / O | `LocalStepperImpl` |
| `ColorPicker.kt`、`ColorPalette.kt` | T / PS / O；Palette 无槽 | `LocalColorPickerImpl` |
| `CalendarDatePicker.kt`、`DatePicker.kt`（`DatePicker`/`TimePicker`） | T / PS / O；Date/TimePicker 无槽 | `LocalCalendarDatePickerImpl` |
| `NumberPicker.kt`、`PickerView.kt`、`PageControl.kt` | T / ST | 取值与分页控件，无替换槽 |
| `Snackbar.kt`（`Snackbar`/`SnackbarHost`/`SnackbarHostState`）、`Toast.kt`（`Toast`/`ToastHost`） | T / DC / ST；Toast 为 PS/O | 两套反馈宿主能力，`Toast` 有槽；`SnackbarHost` 为新增宿主状态机 |
| `Tooltip.kt`（`Tooltip`/`RichTooltipBox`） | T / DC | 简单气泡 + 新增富文本气泡，均走 `ComponentStyles.tooltipShape` |
| `ScrollBar.kt` | T / DC | 新增横竖可拖拽滚动条，形状/厚度/最短滑块走主题令牌 |
| `ContentUnavailableView.kt` | T / DC | 新增 iOS 空态：图标 + 标题 + 说明 + 操作区，走主题令牌 |
| `PullToRefresh.kt`、`NavigationRail.kt`、`FloatingActionButton.kt`、`FloatingToolbar.kt`、`BreadcrumbBar.kt`、`List.kt`（`AppleList`/`SwipeableListRow`/`ListRowDivider`）、`ListRow.kt`（`ListRow`/`SwitchListRow`/`NavigationListRow`）、`ToggleButton.kt`、`IconButton.kt`、`SystemPlaceholders.kt` | T / 部分 ST | 组合型控件；列表行未强制走 `BasicComponent` |

### 2.2 `applewidgets-ui/preference`（8 个文件）

| 控件 | 实现 | 状态 |
|---|---|---|
| `SwitchPreference.kt` | `@NonRestartableComposable` + `BasicComponent` + `Switch`，`rememberUpdatedState`，行点击补触觉 | [通过] 参数顺序已对齐 |
| `CheckboxPreference.kt` | 同上 + `Checkbox`，行点击补触觉 | [通过] |
| `RadioButtonPreference.kt` | 同上 + `RadioButton`，行点击补触觉 | [通过] |
| `SliderPreference.kt` | 同上 + `Slider`，`showValue` 归入 Boolean 区 | [通过] |
| `RangeSliderPreference.kt` | 新增：`BasicComponent` + `RangeSlider` 放 `bottomAction`，百分比放 `endActions` | [通过] 新增即对齐 |
| `ArrowPreference.kt` | 同上，纯行点击 | [通过] 参数顺序已对齐 |
| `DropdownPreference.kt`、`SpinnerPreference.kt` | 持有 `mutableStateOf(false)`，经 `ArrowPreference` 间接基于 `BasicComponent`；已加 `@NonRestartableComposable` | [通过] 参数顺序已对齐 |

8/8 都基于 `BasicComponent`（6 直接 + 2 间接），8/8 参数顺序符合 `AGENTS.md:31-45`，8/8 有 `@NonRestartableComposable`。

### 2.3 `applewidgets-ui/layout`（8 个文件）

`Form.kt`（`Form`/`FormSection`）、`GroupedList.kt`（`GroupedSection`/`GroupedList`/`GroupedDivider` + `LocalGroupedSection`）、`NavigationBar.kt`、`NavigationStack.kt`（`NavigationController<T>`）、`Scaffold.kt`（`Scaffold`/`ScaffoldOverlayHost`）、`TabBar.kt`、`AppBar.kt`（`TopAppBar`/`SmallTopAppBar`/`AppBarScrollBehavior`）、`FloatingNavigationBar.kt`。  
实现：主题令牌 + 容器组合；`ScaffoldOverlayHost` 已按约定把 `content` 放最后，`AppBarScrollBehavior` 为纯逻辑状态机并有 commonTest。

### 2.4 `applewidgets-ui/overlay`（9 个文件）

`Alert.kt`、`Sheet.kt`、`ActionSheet.kt`、`ListPopup.kt`、`DropdownMenu.kt`（含 `DropdownMenuPanel`/`AnchoredDropdownMenu`/`ContextMenu`/`CascadingDropdownMenu` 等）、`IconCascadingDropdownMenu.kt`、`ProgressDialog.kt`、`PlatformOverlay.kt`、`CascadingListPopup.kt`。

- 浮层统一走 `PlatformDialogOverlay` / `PlatformAnchoredPopup`：`PlatformOverlay.kt:21-69`，能力缺失时退化为全屏遮罩。
- 有 3 个替换槽：`LocalAlertImpl`、`LocalSheetImpl`、`LocalDropdownMenuImpl`，全部被 Oink 覆盖。
- `Alert` 参数已按约定重排为 `onDismissRequest → title → actions → modifier → message`，调用点均为具名参数。

### 2.5 `applewidgets-ui/macos`（18 个文件）

`TitleBar`/`TrafficLights`、`PushButton`/`HelpButton`、`Menu` 族、`MenuBar`、`Sidebar`/`NavigationSplitView`、`Toolbar`/`ToolbarSearchField`、`Inspector`、`ComboBox`、`DisclosureGroup`、`MacTabView`、`Outline`、`Popover`、`PreferencePane`、`RadioButton`/`RadioGroup`、`Stepper`、`TableRow`、`TokenField`。  
实现：主题令牌 + macOS 密度；多处硬编码圆角/尺寸/色值（见第 5 节），且无独立 `TextStyles` 语义（AGENTS 已标注后续可独立）。

### 2.6 `applewidgets-ui/liquid`、`shape`、`platform`、`theme`

| 包 | 内容 | 实现方式 |
|---|---|---|
| `liquid` | `LiquidGlass`、`LiquidGlassScene`、`LiquidGlassButton`/`IconButton`/`Toolbar`/`NavigationBar`/`Chip`、`LiquidGlassCard`/`Pill`/`Scrim` | `LocalLiquidBackdrop` + `backdrop` 依赖 + 半透明降级 |
| `shape` | `continuousCornerShape`/`rememberContinuousCornerShape` | `LocalContinuousCornerEnabled`，不可用回退普通圆角 |
| `platform` | `AppleCapabilities`、`AppleSystemBridge`、`performToggleHaptic`、`safeStatusBarsPadding`/`safeNavigationBarsPadding` | `expect/actual` + 能力开关，false 时降级 |
| `nav` | `NavEntry`/`NavBackStack`/`NavController`/`NavDisplay`/`rememberNavController` | 轻量导航运行时；`@Stable` 状态机 + `AnimatedContent` 页面切换，`clear()` 回到起始页且栈底保留，17 个纯逻辑测试 |
| `theme` | `AppleWidgetsTheme`、`Colors`、`TextStyles`、`ComponentStyles`、`Motion`、`ThemeController` | 单入口注入 5 个 Local；`ComponentStyles.kt` 集中形状/尺寸 |

### 2.7 Gallery（`shared`）

`shared/src/commonMain/kotlin/zhiqiu/app/component/` 下 51 个 Section，`App.kt` 按“顺序对齐 miuix MainPage”注册；桌面入口 `desktopApp/src/main/kotlin/zhiqiu/app/main.kt:6-11`，Oink 独立展示页 `shared/.../oink/OinkShowcase.kt:48-112`。

---

## 3. Oink 组件清单与实现方式

### 3.1 主题与令牌（对齐做法正确）

| 文件 | 内容 |
|---|---|
| `oink/theme/OinkTheme.kt:98,113,126` | 3 个重载；核心实现 `:187-191` 调 `AppleWidgetsTheme(colors=oinkAppleColors(...), textStyles=oinkAppleTextStyles(...), styles=OinkComponentStyles)`，`:192` 注入 `ProvideOinkComponents` |
| `oink/theme/OinkColors.kt:22-73,123-227` | 45 个色令牌，数值取自 oink-ui tokens.css；含 `oinkMix` 复刻 `color-mix` |
| `oink/theme/OinkTheme.kt:29-74` | 16 个 `OinkTextStyles` |
| `oink/theme/OinkComponentStyles.kt:14-29` | 构造 apple `ComponentStyles`，形状来自 `OinkShape`、尺寸来自 `OinkMetrics` |
| `oink/theme/OinkMotion.kt:20-52` | 全部转发 apple `Motion`，仅 `wobbly()` 为 Oink 自有 |
| `oink/theme/OinkBridge.kt:18-59` | Oink 令牌 → apple 语义槽桥接 |
| `oink/theme/OinkShape.kt:35,169,179` | `OinkShape` / `OinkRadii` / `OinkMetrics` |
| `oink/theme/OinkThemeController.kt:32-55` | 自建 controller + `rememberOinkThemeController` |

结论：**换皮肤 = 换令牌** 这条做到了，Oink 专属视觉留在 `oink/` 内，没有反向污染组件库。

### 3.2 替换槽覆盖（19/19，完整）

`OinkOverrides.kt:75-99` 注入全部槽：`LocalSwitchImpl`、`LocalCheckboxImpl`、`LocalRadioButtonImpl`、`LocalSliderImpl`、`LocalTextFieldImpl`、`LocalSearchBarImpl`、`LocalCardImpl`、`LocalBadgeImpl`、`LocalSegmentedControlImpl`、`LocalTabRowImpl`、`LocalProgressViewImpl`、`LocalDropdownMenuImpl`、`LocalSheetImpl`、`LocalStepperImpl`、`LocalColorPickerImpl`、`LocalLinearProgressViewImpl`、`LocalToastImpl`、`LocalAlertImpl`、`LocalCalendarDatePickerImpl`。适配函数位于同文件 `:101-311`，均为 `XxxParams` → `OinkXxx` 的薄映射。

### 3.3 Oink 公开组件（109 个，按包分组）

| 包 | 组件 | 实现方式 |
|---|---|---|
| `basic` | `OinkButton`/`OinkIconButton`、`OinkSwitch`、`OinkCard`/`OinkGroup`/`OinkGroupTitle`/`OinkRow`/`OinkRowDivider`、`OinkBadge`/`OinkTag`/`OinkChip`、`OinkProgress`/`OinkRing`、`OinkSpinner`/`OinkDots`/`OinkTail`、`OinkRadio`/`OinkRadioLabel`、`OinkCheckbox`/`OinkCheckboxLabel`、`OinkSlider`、`OinkSegmented`、`OinkTabs`、`OinkAccordionItem`、`OinkVerticalScrollbar`、`OinkAlert`/`OinkEmptyState`/`OinkSkeleton`/`OinkKbd`、`OinkLogo`、`OinkText`/`OinkIcon` | `OinkButton`/`OinkIconButton`/`OinkEmptyState` 为**薄委托**（分别调 `AppleButton`、`ContentUnavailableView`）；其余为**自绘 + 自建动画/状态**（例：`OinkSwitch.kt:71-124`） |
| `form` | `OinkTextarea`、`OinkNumberInput`、`OinkPinInput`、`OinkField`、`OinkOptionCard`、`OinkHotkey`、`OinkFileDrop`、`OinkTextField`、`OinkSearchInput`、`OinkCalendar`、`OinkDatePicker`、`OinkSelect`、`OinkMultiSelect`、`OinkCombobox`、`OinkColorSwatches`、`OinkColorPicker`、`OinkStepper` | 自实现；`OinkSelect`/`OinkSelectExtra` 用 `PlatformAnchoredPopup` 做能力降级 |
| `data` | `OinkAvatar`/`OinkAvatarGroup`/`OinkRating`、`OinkImage`、`OinkTable`、`OinkStat`、`OinkCount`、`OinkDescriptionList`、`OinkTimeline`、`OinkTree`、`OinkCode`、`OinkReaction` | 自绘 + 动画 |
| `layout` | `OinkStack`/`OinkInline`/`OinkGrid`/`OinkDivider`/`OinkScrollArea`/`OinkPageHeader`/`OinkSection`/`OinkToolbar`/`OinkAppShell`/`OinkNav`/`OinkTabBar`/`OinkSplitPane` | 自实现布局，`OinkSplitPane` 自建拖拽状态 |
| `overlay` | `OinkMenu`/`OinkMenuItem`/`OinkMenuSeparator`/`OinkMenuLabel`、`OinkDialog`、`OinkTooltip`、`OinkToast`/`OinkToastHost`、`OinkPopover`/`OinkContextMenu`/`OinkDrawer`/`OinkSheet`/`OinkPanel`/`OinkCommandPalette` | 自实现；`OinkMenu`/`OinkTooltip` 用 `PlatformAnchoredPopup`，`OinkDialog` 用 `PlatformDialogOverlay` |
| `primitives` | `OinkSurface`/`OinkBox`/`OinkContainer`/`OinkCenter`/`OinkSpacer`/`OinkAspectRatio`/`OinkPage`/`OinkList`/`OinkStickyHeaderBar` | 自实现基础容器 |
| `nav` | `OinkBreadcrumb`、`OinkPagination`、`OinkSteps` | 自实现 |
| `responsive` | `OinkShow`、`OinkHide` | 自实现响应式显示 |
| `theme` | `OinkTheme`（3 重载）、`rememberOinkThemeController` | 主题包装 / 状态工厂 |

### 3.4 Oink 的核心问题

`AGENTS.md:104-112` 要求：**能力在组件库，皮肤只调色；同名组件薄委托，不重复实现动画与状态机**。实际情况：

- [通过] `OinkButton`/`OinkIconButton` 薄委托，复用 `ButtonStyle`/`ButtonState`/`ButtonStateGlyphs`；`OinkEmptyState` 已改为委托 `ContentUnavailableView`，仅保留 Oink 图标托底。
- [通过] `OinkMotion` 转发 apple `Motion`。
- [通过] 19 个槽全部覆盖，主页组件名不变。
- [偏差] `OinkToast.kt:100-141` 自建 `OinkToastState`（3 个 `mutableStateOf` + `delay(3000L)` + `AnimatedVisibility`），而 apple `Toast.kt:67-81` 已有另一套 `ToastHost`（`delay(1800L)`）。
- [偏差] `OinkSwitch.kt:71-124` 自建 `animateColorAsState`/`animateDpAsState` + 自绘，apple `Switch.kt:45-88` 也有同构实现。
- [偏差] Sheet/Dialog/Menu/Calendar/TextField/Checkbox/Radio/Tabs/Segmented/Badge/Progress/Stepper/ColorPicker/Avatar/Tooltip/Breadcrumb 等均为两套实现；运行时通过槽只走 Oink 版，但维护成本翻倍。
- [建议] 后续把 Oink 侧状态机/动画逐步收敛到 `applewidgets-ui` 的能力层，Oink 只保留 `Params` 适配 + 令牌；`OinkOverrides.kt` 清单继续作为唯一注入点。

---

## 4. miuix 控件 ↔ 本项目对齐矩阵

### 4.1 已有且基本同构

| 类别 | miuix | 本项目 |
|---|---|---|
| 按钮/行原语 | `Button`/`TextButton`/`IconButton`/`FloatingActionButton`/`BasicComponent` | `Button`/`IconButton`/`FloatingActionButton`/`BasicComponent` |
| 选择 | `Switch`/`Checkbox`/`RadioButton` | 同名组件 + 3 个覆盖槽 |
| 输入 | `TextField`/`SearchBar`/`NumberPicker`/`ColorPicker`/`ColorPalette` | 同名组件（TextField/SearchBar/ColorPicker 有槽） |
| 列表/容器 | `Card`/`Surface`/`Divider`/`Badge`/`ScrollBar`/`PullToRefresh` | `Card`/`Surface`/`Separator`/`Badge`/`ScrollBar`/`PullToRefresh` |
| 反馈 | `Snackbar`/`SnackbarHost`/`TooltipBox`/`RichTooltipBox` | `Snackbar`/`SnackbarHost`/`Toast`/`Tooltip`/`RichTooltipBox` |
| 导航 | `NavigationBar`/`NavigationRail`/`TabRow`/`BreadcrumbBar`/`Scaffold` | 同名组件（NavigationRail 无槽） |
| 浮层 | `Dropdown`/`Spinner`/`BottomSheet`/`Dialog`/`ListPopup` | `DropdownMenu`/`SpinnerPreference`/`Sheet`/`Alert`/`ListPopup` |
| 进度 | `LinearProgressIndicator`/`CircularProgressIndicator`/`InfiniteProgressIndicator` | `LinearProgressView`/`ProgressView`/`CircularProgressView`/`Gauge` |
| Preference | `Arrow`/`Switch`/`Checkbox`/`RadioButton`/`Slider`/`RangeSlider`/`Dropdown`/`Spinner` Preference | 8 个同名 Preference（含新增 `RangeSliderPreference`） |
| 玻璃 | `Glass*`（Button/Card/Search/TabRow/NavigationBar/Popup…） | `LiquidGlass*`（Scene/Button/IconButton/Toolbar/NavigationBar/Chip/Card/Pill/Scrim） |

### 4.2 明确缺失（按 miuix 清单）

| 缺失项 | 归属 | 建议动作 |
|---|---|---|
| [已完成] `RangeSliderPreference` | `miuix-preference` | 已新增 `preference/RangeSliderPreference.kt` + Gallery Section |
| [已完成] `ScrollBar` | `miuix-ui` | 已新增 `basic/ScrollBar.kt` + Gallery Section，颜色/形状走主题令牌 |
| [已完成] `SnackbarHost` | `miuix-ui` | 已在 `Snackbar.kt` 增加 `SnackbarHostState`/`SnackbarHost` + Gallery Section |
| [已完成] `RichTooltipBox` | `miuix-ui` | 已在 `Tooltip.kt` 增加富文本气泡 + Gallery Section |
| [已完成] `TopAppBar`/`SmallTopAppBar` + `AppBarScrollBehavior`、`FloatingNavigationBar`、`TabRowStyle.Contoured` | `miuix-ui` | 已按 iOS 语义裁剪补齐；`MiuixScrollBehavior` 完整滚动联动仍属 P2 |
| `OverlayCascadingListPopup`/`WindowCascadingListPopup` | `miuix-ui`/`preference` | 现有 `IconCascadingDropdownMenu` 只覆盖图标下拉，列表级联待补 |
| [部分] 导航运行时：`NavDisplay`/`NavController`/`NavBackStack`/`NavEntry` 已做；`NavPredictiveBackDriver`/`NavExpandTransition` 未做 | `miuix-nav` | 轻量运行时已落地并有 17 个测试；预测返回/展开转场仍属 P2 |
| `Backdrop`/`BackdropEffects`/`LayerBackdrop`/`ProgressiveBlur` 等原语 | `miuix-blur` | 当前依赖库 + `LiquidGlassScene` 只覆盖视觉，原语层缺失 |
| `GlassMaterials`/`GlassStyles`/`EdgeStroke`/`RuntimeShader`/`TiltLight` | `miuix-material` | 建议先补形状/材质令牌，再谈 Shader |
| `VariableSymbol`/`VariableSymbolPainter` | `miuix-icons-symbol` | 缺失，按需引入 |
| `squircleBackground`/`squircleClip` + SDF 烘焙 | `miuix-squircle` | `ContinuousCorner` + `OinkShape` 为近似，未达同能力 |
| `MiuixWindow`/`WindowDraggableArea` | `miuix-window` | desktop-only 窗口能力，当前无 |
| Baseline Profile + UI 测试体系 | 工程 | 已建 `commonTest` 基线（4 个状态机测试），UI 测试与 Baseline Profile 仍缺；miuix 约 100 个测试文件 |

### 4.3 本项目独有（miuix 无同名）

`DatePicker`/`TimePicker`、`Gauge`/`PageControl`/`PickerView`/`Stepper`、`Toast`、`SecureField`/`TextEditor`、整套 `macos/` 控件族，以及 Oink 的 `OinkAccordion`/`OinkCalendar`/`OinkFeedback`/`OinkResponsive`/`OinkTable`/`OinkTree`/`OinkCommandPalette` 等。  
这些是差异化能力，保留；但要注意不要形成“第二套实现体系”。

---

## 5. “做对了吗”——逐条规范检查

| 规范（`AGENTS.md`） | 状态 | 证据 / 问题 |
|---|---|---|
| Theme 单入口，不依赖 Material3 | [通过] | `AppleWidgetsTheme.kt:23-65`；commonMain 无 Material3 API |
| 颜色只走 Theme | [通过] | 全库组件已走语义色；剩余字面量仅为 `COMPONENT_RULES.md` 允许的例外：调色板数据色、LiquidGlass 材质高光、macOS 交通灯 |
| 形状/高度只走 Theme | [通过] | `ComponentStyles` 74 个令牌、`Colors` 28 个语义色；macOS 全量收口，仅保留规则允许的例外；`borderWidth`/`shadow`/`widthIn`/默认宽度未纳入本轮口径 |
| Defaults + Colors 成对、颜色工厂 `@Composable` | [部分] | 28 个 Defaults（新增 `ScrollBarDefaults`/`RangeSliderPreference` 无独立 Colors）；`SnackbarHost` 状态机与 `ToastHost` 并存，后续可抽象 |
| Preference 委托 `BasicComponent` | [通过] | 8/8 符合（6 直接 + 2 经 `ArrowPreference`），含新增 `RangeSliderPreference` |
| 参数顺序：回调 → Modifier → Boolean → 视觉 → content | [通过] | 8 个 Preference + `Alert` + `ToggleButton`（2 重载）+ `ScaffoldOverlayHost` 已按约定重排；调用点均为具名参数，已编译验证 |
| 薄包装 `@NonRestartableComposable` | [通过] | 8/8 Preference 均有注解（含 `DropdownPreference`/`SpinnerPreference`/`RangeSliderPreference`） |
| `rememberUpdatedState` 用于长生命周期回调 | [通过] | `Switch.kt:43`、`SwitchPreference.kt:37`、`Checkbox.kt`、`RadioButton.kt` 等 |
| Toggle 触觉在点击回调里 | [通过] | `Switch`/`Checkbox`/`RadioButton`/`ToggleButton`/`macos.RadioButton`/`macos.RadioGroup` 与 `SwitchPreference`/`CheckboxPreference`/`RadioButtonPreference` 行点击均已补触觉 |
| 正确设置 `Role` | [部分] | `Switch.kt:62` 为 `Role.Switch`，Preference 传 `Role.Switch`；其他 Toggle 需逐个核对 |
| 浮层能力降级 | [通过] | `PlatformOverlay.kt:21-69`，Alert/Sheet/ActionSheet/ProgressDialog/ListPopup/DropdownMenu 均走封装 |
| 平台专有 API 走能力层 | [通过] | commonMain 搜索 `android.*`/`UIKit`/`AppKit`/`AWT` 为 0；`AppleCapabilities`/`AppleSystemBridge` 提供 expect/actual |
| 新组件必须配 Gallery Section | [部分] | 51 个 Section，已补齐基础/布局/浮层/macOS 核心集；未单独演示的仅为 `LiquidGlass`/`LiquidGlassPill`/`LiquidGlassScrim` 原语（需 Scene 上下文，组合件已在 `LiquidGlassSection` 演示）与 macOS 组合件（`TitleBar`/`Toolbar`/`Inspector`/`MacTabView`/`Outline`/`Popover`/`PreferencePane`/`TableRow`/`NavigationSplitView`，核心集已在 `MacOsSection` 演示） |
| 全端可编译 | [通过] | JVM 三模块与 iOS arm64 两模块编译成功，0 warning |
| 库模块测试 | [部分] | `applewidgets-ui/src/commonTest` 有 `SnackbarHostStateTest`（4 测试）且 `jvmTest` 通过；`oink/src` 仍 0 测试，UI 测试因当前 headless 环境 Skiko 加载失败未纳入 |
| Oink 同名组件薄委托 | [偏差] | `OinkButton`/`OinkIconButton`/`OinkEmptyState` 薄委托；其余 100+ 自实现 |
| 皮肤槽清单同步 | [通过] | 19 个槽与 `OinkOverrides.kt` 一一对应，`AGENTS.md:99-101` 清单一致 |

---

## 6. 补齐清单（按优先级，可直接开工）

### P0 — 规范债（低风险，先做）

| 项 | 状态 | 具体动作 / 结果 |
|---|---|---|
| P0-1 触觉补齐 | [已完成] | `Checkbox`/`RadioButton`/`ToggleButton`/`macos.RadioButton`/`macos.RadioGroup` 与 3 个 Toggle Preference 行点击均调 `performToggleHaptic` |
| P0-2 参数顺序统一 | [已完成] | 7 个原 Preference + 新增 `RangeSliderPreference` + `Alert` + `ToggleButton`（2 重载）+ `ScaffoldOverlayHost` 已重排；全部调用点具名，编译通过 |
| P0-3 令牌收口 | [已完成] | `ComponentStyles` 9 → 66 令牌、`Colors` 26 → 28 语义色；basic/layout/overlay/macos 按当前口径全量收口；剩余为例外与未纳入的 `borderWidth`/`shadow`/`widthIn`/默认宽度 |
| P0-4 薄包装补齐 | [已完成] | `DropdownPreference`/`SpinnerPreference`/`RangeSliderPreference` 均加 `@NonRestartableComposable`，8/8 Preference 符合 |
| P0-5 警告清理 | [已完成] | `OinkAvatar.kt:189`、`OinkNav.kt:89` 已修；新引入的 `SnackbarData` 构造器警告也已修；编译 0 warning |
| P0-6 Gallery 补齐 | [部分] | 新增 4 个 Section；第 5 节列出的其余未演示组件仍待补 |

### P1 — miuix 控件缺口（中风险）

| 项 | 状态 | 关键文件 / 结果 |
|---|---|---|
| P1-1 `RangeSliderPreference` | [已完成] | `applewidgets-ui/.../preference/RangeSliderPreference.kt`、`shared/.../component/RangeSliderPreferenceSection.kt`、`App.kt` |
| P1-2 `ScrollBar` | [已完成] | `applewidgets-ui/.../basic/ScrollBar.kt` + `ScrollBarSection.kt`；支持横竖拖拽，颜色/形状走主题 |
| P1-3 `SnackbarHost` | [已完成] | `applewidgets-ui/.../basic/Snackbar.kt` 增加 `SnackbarHostState`/`SnackbarHost`/`rememberSnackbarHostState` + `SnackbarHostSection.kt` |
| P1-4 `RichTooltipBox` | [已完成] | `applewidgets-ui/.../basic/Tooltip.kt` 增加富文本气泡 + `RichTooltipBoxSection.kt` |
| P1-5 导航/顶栏控件 | [已完成] | `TopAppBar`/`SmallTopAppBar` + `AppBarScrollBehavior`、`FloatingNavigationBar`、`TabRowStyle.Contoured` 已补齐并注册 Gallery |
| P1-6 级联列表弹层 | [已完成] | `CascadingListPopup`，复用 `PlatformAnchoredPopup` + `CascadingListPopupSection` |
| P1-7 空态控件 | [已完成] | `ContentUnavailableView` + `ContentUnavailableViewSection`，Oink 可后续薄委托 |
| P1-8 Oink 对应槽 | 若新增控件需要换肤，同步加 `XxxParams` + `LocalXxxImpl` 并在 `OinkOverrides.kt` 注入；`TabRowParams` 已同步 style | 两处清单同步更新 |

### P2 — 能力与工程（大工程，单独立项）

| 项 | 说明 |
|---|---|
| P2-1 导航运行时 | [部分] `NavDisplay`/`NavController`/`NavBackStack`/`NavEntry` 已落地并有测试；预测返回/展开转场未做 |
| P2-2 模糊/材质原语 | 对标 `miuix-blur` + `miuix-material`：`Backdrop`、`GlassMaterials`、`EdgeStroke`、`RuntimeShader`；能力不可用按半透明降级 |
| P2-3 超椭圆 | 对标 `miuix-squircle`：从 `ContinuousCorner`/`OinkShape` 升级到完整 squircle 修饰器与 SDF |
| P2-4 测试体系 | [部分] `applewidgets-ui/commonTest` 24 个测试已覆盖状态机；`desktopTest`、`oink` 测试与交互/像素测试未做 |
| P2-5 Baseline Profile | 对标 miuix Android baselineprofile 任务 |
| P2-6 Desktop 窗口能力 | 对标 `miuix-window`（desktop only，JNA 系统装饰/拖拽） |
| P2-7 图标符号 | 对标 `miuix-icons-symbol` 的可变字体符号 |

---

## 7. 新增组件标准流程（按 miuix + AGENTS 对齐）

1. 明确控件归属：`basic` / `preference` / `layout` / `overlay` / `macos`；能力必须落在 `applewidgets-ui`。
2. 写 `XxxDefaults`（尺寸 `val`）+ `XxxColors`（`@Immutable data class`，`@Composable` 工厂，`@Stable color(enabled)`）。
3. 参数顺序：`onClick/onValueChange` 等回调 → `modifier` → `enabled` → 视觉参数 → `content` 最后。
4. 颜色/文本/形状尺寸只读 `AppleWidgetsTheme.colorScheme/textStyles/componentStyles`；需要调用方覆盖用 `Shape?`/`Dp?` 可空参数，null 走主题。
5. 需要换肤的控件：同时定义 `XxxParams` + `LocalXxxImpl`；组件体第一件事查槽。
6. 在 `oink/theme/OinkOverrides.kt` 注入 Oink 适配函数；适配函数只做参数映射，不复制动画/状态机。
7. Toggle 类在点击回调里调 `performToggleHaptic`，设置正确 `Role`；长生命周期闭包用 `rememberUpdatedState`。
8. 浮层统一走 `PlatformDialogOverlay` / `PlatformAnchoredPopup`；平台能力走 `AppleCapabilities` / `AppleSystemBridge`。
9. 写 Gallery：`shared/.../component/{Name}Section.kt`，并在 `shared/.../App.kt` 注册；默认态/变体/disabled 都要可见。
10. 加测试：`commonTest` 覆盖纯逻辑，`desktopTest` 覆盖交互与降级。
11. 编译验收：`./gradlew :applewidgets-ui:compileKotlinJvm :oink:compileKotlinJvm :shared:compileKotlinJvm` 与 `./gradlew :applewidgets-ui:compileKotlinIosArm64 :oink:compileKotlinIosArm64`。
12. Desktop 目视确认；提交信息用中文简短说明意图。

---

## 8. 验收记录

| 时间 | 命令 | 结果 |
|---|---|---|
| 2026-12-10 | `OinkMenu` 内容宽度测量 | 默认按内容收宽，范围 180–320 dp。JVM、iOS arm64 编译和 Android 打包通过。Android 模拟器确认首页短菜单从满宽收至约 180 dp，设置项可正常打开。 |
| 2026-12-02（盘点时） | JVM 三模块 + iOS arm64 两模块编译 | BUILD SUCCESSFUL；oink 2 条 warning |
| 2026-12-02（第一批落地后） | `./gradlew :applewidgets-ui:compileKotlinJvm :oink:compileKotlinJvm :shared:compileKotlinJvm --console=plain` | BUILD SUCCESSFUL；0 warning |
| 2026-12-02（第一批落地后） | `./gradlew :applewidgets-ui:compileKotlinIosArm64 :oink:compileKotlinIosArm64 --console=plain` | BUILD SUCCESSFUL；0 warning |
| 2026-12-02（第二批规范对齐后） | JVM 三模块 + iOS arm64 两模块编译 | BUILD SUCCESSFUL；0 warning |
| 2026-12-02（第三批清债后） | 同上全量命令 | BUILD SUCCESSFUL；4 个测试通过；0 warning |
| 2026-12-02（新增控件后） | 同上全量命令 | BUILD SUCCESSFUL；7 个测试通过；0 warning |
| 2026-12-02（导航/Gallery 全量补齐后） | `./gradlew :applewidgets-ui:compileKotlinJvm :oink:compileKotlinJvm :shared:compileKotlinJvm :applewidgets-ui:jvmTest :applewidgets-ui:compileKotlinIosArm64 :oink:compileKotlinIosArm64 --console=plain` | BUILD SUCCESSFUL；24 个测试通过；0 warning；IDE lint 0 error/0 warning |
| 2026-12-02 | IDE lint（applewidgets-ui / oink / shared 源码根） | 0 error / 0 warning |
| 2026-12-02 | 新增 `COMPONENT_RULES.md`，`AGENTS.md` 建立入口 | 规则文档含参数模板、令牌映射、硬规则、执行流程、AI 提示词模板 |
| 2026-12-02 | 代码扫描 | applewidgets-ui commonMain 111 文件；Gallery 51 Section；`ComponentStyles` 74 令牌、`Colors` 28 语义色；按当前扫描口径允许例外外硬编码为 0（`borderWidth`/`shadow`/`widthIn`/默认宽度未纳入）；oink 19 个替换槽不变；4 个 commonTest 文件（24 个测试） |

---

## 9. 下次更新时请复核

- [x] P0-1/2/3/4/5 已全部落地；P0-6 其余原有未演示组件仍待补
- [ ] 测试扩面：已有 4 个 `commonTest`，`oink` 与 UI 交互测试仍待补
- [ ] Oink 是否仍有重复状态机；薄委托比例是否提升（当前仍以自实现为主）
- [x] `AGENTS.md:99-101` 的覆盖清单与 `OinkOverrides.kt` 仍同步（新增控件未引入新槽）
- [x] 本文件第 4.2 节 4 项已转为“已完成”，剩余 P1/P2 项待推进

> 本文件是“对齐账本”，不是一次性报告。每次新增/重构组件后，请同步更新第 2、3、4、5、8 节。

---

## 10. 基础属性补齐 Checklist（OinkText 及其他控件）

### 10.1 原则

1. **基础属性不是高级特性**：文本控件的 `fontWeight`/`fontSize`/`textAlign`/`maxLines`/`minLines`/`overflow`/`softWrap`/`style`，按钮的 `enabled`/`shape`/`colors` 等，属于组件的“基本表达能力”，不能因为皮肤实现而缺失。
2. **组件库与皮肤的同名控件属性应对齐**：`applewidgets-ui.Text` 有的能力，`OinkText` 也必须有；差异只能体现在默认值和令牌，不能体现在“有没有这个参数”。
3. **合并样式而不是覆盖样式**：用 `style.merge(TextStyle(...))`，保留 `style` 中未显式传入的字号、行高、字距等；不要用 `style.copy(...)` 把调用方样式覆盖掉。
4. **参数顺序仍按 `COMPONENT_RULES.md`**：回调 → `modifier` → Boolean → 视觉参数 → content；新增基础属性放在视觉参数区。
5. **补齐后必须更新 Gallery**：用 Section 展示新增属性的实际效果（如粗体、字号、对齐、多行）。

### 10.2 本次范围

| 项 | 现状 | 目标 | 状态 |
|---|---|---|---|
| `OinkText.fontWeight` | [缺失] 无法设粗体，调用方只能 `style.copy(fontWeight=...)` | 新增 `fontWeight: FontWeight? = null`，与 apple `Text` 对齐 | [已完成] |
| `OinkText.fontSize` | [缺失] | 新增 `fontSize: TextUnit = TextUnit.Unspecified` | [已完成] |
| `OinkText.minLines` | [缺失] | 新增 `minLines: Int = 1` | [已完成] |
| `OinkText.onTextLayout` | [缺失] | 新增 `onTextLayout: ((TextLayoutResult) -> Unit)? = null` | [已完成] |
| `OinkText` 样式合并 | `style.copy(...)` 会覆盖部分 style 语义 | 改为 `style.merge(TextStyle(...))` | [已完成] |
| `OinkText` 参数顺序 | `style` 位于 `color` 之后、布尔参数之前 | 与 apple `Text` 对齐：`color → fontSize → fontWeight → textAlign → overflow → softWrap → maxLines → minLines → onTextLayout → style` | [已完成] |
| `OinkText` Gallery | 无专门属性演示 | 在 `OinkSection` 展示粗体、字号、对齐、单行 | [已完成] |
| `OinkButton` 形状/尺寸 | [缺失] 固定 `CircleShape` + `size.height` | 新增 `shape`/`minWidth`/`minHeight` 可空覆盖，两个重载均透传 | [已完成] |
| `OinkSwitch` 回调 | [缺失] 回调非空 | 改为 `((Boolean) -> Unit)?`，与 apple `Switch` 对齐 | [已完成] |
| `OinkTextField` `readOnly`/`textStyle` | [缺失] | 新增并透传 `BasicTextField`；`OinkTextFieldImpl` 同步映射 | [已完成] |
| `OinkBadge`/`OinkIcon` | 与 apple 同族能力基本一致 | 保持现状；无需新增基础属性 | [已完成] |
| `App.kt` `Greeting` | [缺失] 基线引用了不存在的 `Greeting` | 改为字面量 `aboutSummary = "AppleWidgets · Oink"`，消除编译错误 | [已完成] |

### 10.3 审计方法

1. 列出 applewidgets-ui 同名控件的公开参数。
2. 列出 oink 同名控件的公开参数。
3. 差集即为“基础属性缺口”；只补通用表达能力，不把平台专属能力硬塞进组件。
4. 每个改动都要有 Gallery 或测试覆盖。

### 10.4 验收

- `./gradlew :applewidgets-ui:compileKotlinJvm :oink:compileKotlinJvm :shared:compileKotlinJvm --console=plain`
- `./gradlew :applewidgets-ui:jvmTest :applewidgets-ui:compileKotlinIosArm64 :oink:compileKotlinIosArm64 --console=plain`
- IDE lint 0 error / 0 warning
- 本节状态由 `[已完成]` 回填为 `[已完成]` 或 `[部分]`
- 2026-12-02 验收：上述两条命令均 BUILD SUCCESSFUL；24 个测试通过；0 warning；IDE lint 0 error / 0 warning

---

## 11. Compose 基础组件基础属性全量补齐 Checklist

### 11.1 审计口径

对照 `miuix-ui/basic` 与 Compose/Material3 通行惯例，只补“基础表达能力”：`modifier`、`enabled`、`shape`、`colors`、`interactionSource`、`role`、文本属性、步长/提交回调、只读态等。平台专属或主观审美差异不算缺口。

### 11.2 高优先级缺口（全量补齐）

| 组件 | 缺失属性 | 状态 |
|---|---|---|
| `IconButton` | `interactionSource`、`colors`、`shape` | [已完成] |
| `Switch` | `interactionSource` | [已完成] |
| `Checkbox` | `colors`、`interactionSource` | [已完成] |
| `RadioButton` | `interactionSource` | [已完成] |
| `Slider` | `colors`、`steps`、`onValueChangeFinished` | [已完成] |
| `RangeSlider` | `colors`、`steps`、`onValueChangeFinished` | [已完成] |
| `TextField` | `colors`、`interactionSource`、`shape`、`onTextLayout` | [已完成] |
| `SegmentedControl` | `colors`、`enabled` | [已完成] |
| `ProgressView` / `LinearProgressView` | `colors` | [已完成] |
| `Card` | `onClick`、`enabled` | [已完成] |
| `Badge` | `contentColor` | [已完成] |
| `Separator` | `thickness` | [已完成] |

### 11.3 中优先级缺口（一并补齐）

| 组件 | 缺失属性 | 状态 |
|---|---|---|
| `Button(text)` 重载 | `shape`、`interactionSource`、`insideMargin` | [已完成] |
| `SearchBar` | `readOnly`、`textStyle` | [已完成] |
| `TextEditor` | `readOnly` | [已完成] |
| `TabRow` | `enabled` | [已完成] |
| `Stepper` | `step` | [已完成] |

### 11.4 约束

1. 所有新增属性必须走主题令牌或 `XxxDefaults`，不在组件里写死。
2. 有 `LocalXxxImpl` 的组件必须同步更新 `XxxParams` 和 `OinkOverrides.kt` 适配函数，避免 Oink 主题丢属性。
3. 参数顺序按 `COMPONENT_RULES.md`：回调 → `modifier` → `enabled` → 视觉参数 → content。
4. 更新 Gallery 或测试，验证新属性可用。
5. 完成后执行第 10.4 节验收命令，并补一条本节验收记录。

### 11.5 验收与已知边界

- 2026-12-02 验收：JVM 三模块 + iOS arm64 两模块编译通过，24 个测试通过，0 warning；IDE lint 0 error / 0 warning。
- 新增 `BasicPropertiesSection` 演示 `IconButton`/`Slider`/`ProgressView`/`Card`/`Badge`/`Separator`/`Stepper`/`Checkbox`/`TabRow` 的新属性。
- 边界：所有新属性都已进入对应 `XxxParams`，`OinkOverrides.kt` 已同步；但 Oink 自有实现尚未消费全部新属性（如 `colors`/`steps`），这部分随“Oink 薄委托收敛”继续处理。组件库 API 层不再缺基础属性。

## 2026-12-11 通用控件补齐

- [已完成] `basic/Pagination.kt` 提供有限页码窗口和首尾导航。
- [已完成] `basic/StepIndicator.kt` 提供多步任务的进度和当前步骤展示。
- [已完成] `basic/SplitButton.kt` 组合主操作与辅助操作，复用按钮的加载和禁用行为。

- [已完成] 注册基础 Gallery 和 Oink Workflow 示例。通过 JVM 28 项测试及 iOS arm64 编译，目视核对桌面浅色、深色和禁用态。
