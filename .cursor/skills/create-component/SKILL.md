---
name: create-component
description: 为 AppleWidgets 创建 CMP 组件（basic / preference / macos），含 Defaults/Colors、Gallery Section 注册。触发词：新建组件、添加组件、create component、new composable。
---

# Create an AppleWidgets Component

权威约定见仓库根目录 `AGENTS.md`。本技能只描述流程；与 AGENTS.md 冲突时以 AGENTS.md 与现有源码为准。

## Step 1: 收集需求

1. **名称** — PascalCase（如 `Chip`）
2. **分类** —
   - **basic**：独立控件（Button、Slider…）
   - **preference**：设置行，基于 `BasicComponent`，命名 `XxxPreference`
   - **macos**：macOS 密度/布局组件
   - **overlay / layout**：先与用户确认设计
3. **简述** + **关键参数** + **是否需要 Colors 类**

## Step 2: 读参考实现

| 类型 | 参考文件 |
|------|----------|
| 可点击填充 | `basic/Button.kt` |
| 容器 | `basic/Card.kt` |
| 动画/自绘 | `basic/Switch.kt`、`basic/ProgressView.kt` |
| 设置行 | `preference/SwitchPreference.kt` |
| 行基座 | `basic/BasicComponent.kt` |

## Step 3: 写组件

- basic → `applewidgets-ui/.../basic/{Name}.kt`
- preference → `applewidgets-ui/.../preference/{Name}Preference.kt`
- macos → `applewidgets-ui/.../macos/{Name}.kt`

必须：

- 参数顺序按 AGENTS.md
- `XxxDefaults` +（通常）`@Immutable XxxColors`
- 颜色来自 `AppleWidgetsTheme.colorScheme`
- Preference 委托 `BasicComponent`，控件放 `endActions`

## Step 4: Gallery

1. 建 `shared/src/commonMain/kotlin/zhiqiu/app/component/{Name}Section.kt`：

```kotlin
fun LazyListScope.xxxSection() {
    item(key = "xxx") {
        SmallTitle(text = "Xxx")
        Card(modifier = Modifier.demoCard()) { // 或 padding(horizontal = 12.dp).padding(bottom = 12.dp)，对齐 miuix
            // 默认态 / 变体 / disabled
        }
    }
}
```

2. 在 `App.kt`（或 `MainPage`）按展示顺序注册。

## Step 5: 验证

```bash
./gradlew :applewidgets-ui:compileKotlinJvm :shared:compileKotlinJvm
./gradlew :desktopApp:run
```

## Checklist

1. 组件源码  
2. Defaults / Colors  
3. Gallery Section  
4. 主页注册  
5. 编译通过 + Desktop 目视  
