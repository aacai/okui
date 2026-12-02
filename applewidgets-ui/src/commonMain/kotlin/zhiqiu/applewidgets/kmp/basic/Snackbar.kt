package zhiqiu.applewidgets.kmp.basic

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import zhiqiu.applewidgets.kmp.theme.AppleWidgetsTheme

@Composable
fun Snackbar(
    message: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    colors: SnackbarColors = SnackbarDefaults.colors(),
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clip(AppleWidgetsTheme.componentStyles.overlayShape)
            .background(colors.containerColor)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = message,
            style = AppleWidgetsTheme.textStyles.footnote,
            color = colors.contentColor,
            modifier = Modifier.weight(1f),
        )
        if (actionLabel != null && onAction != null) {
            Spacer(Modifier.width(12.dp))
            Button(
                text = actionLabel,
                onClick = onAction,
                style = ButtonStyle.Plain,
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.containerColor.copy(alpha = 0f),
                    contentColor = colors.actionColor,
                    disabledContainerColor = colors.containerColor.copy(alpha = 0f),
                    disabledContentColor = colors.actionColor.copy(alpha = 0.4f),
                ),
            )
        }
    }
}

/** 当前展示的 Snackbar 数据。 */
@Stable
data class SnackbarData(
    val id: Long,
    val message: String,
    val actionLabel: String?,
    val onAction: (() -> Unit)?,
)

/** Snackbar 宿主状态：同一时刻只展示一条，show 后按时长自动消失。 */
@Stable
class SnackbarHostState {
    private var nextId = 0L

    var currentSnackbar: SnackbarData? by mutableStateOf(null)
        private set

    fun show(
        message: String,
        actionLabel: String? = null,
        onAction: (() -> Unit)? = null,
    ) {
        currentSnackbar = SnackbarData(++nextId, message, actionLabel, onAction)
    }

    fun dismiss() {
        currentSnackbar = null
    }
}

@Composable
fun rememberSnackbarHostState(): SnackbarHostState = remember { SnackbarHostState() }

/**
 * Snackbar 宿主：与 miuix 的 SnackbarHost 对齐，负责定时消失与进出场动画。
 */
@Composable
fun SnackbarHost(
    state: SnackbarHostState,
    modifier: Modifier = Modifier,
    durationMs: Long = SnackbarDefaults.DurationMs,
    contentAlignment: Alignment = Alignment.BottomCenter,
) {
    val data = state.currentSnackbar
    LaunchedEffect(data?.id) {
        if (data == null) return@LaunchedEffect
        delay(durationMs)
        state.dismiss()
    }
    Box(modifier = modifier.fillMaxSize(), contentAlignment = contentAlignment) {
        AnimatedVisibility(
            visible = data != null,
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut() + slideOutVertically { it / 2 },
        ) {
            if (data != null) {
                Snackbar(
                    message = data.message,
                    actionLabel = data.actionLabel,
                    onAction = {
                        data.onAction?.invoke()
                        state.dismiss()
                    },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 16.dp),
                )
            }
        }
    }
}

object SnackbarDefaults {
    const val DurationMs = 4000L

    @Composable
    fun colors(
        containerColor: Color = if (AppleWidgetsTheme.isDark) {
            AppleWidgetsTheme.colorScheme.secondarySystemGroupedBackground
        } else {
            AppleWidgetsTheme.colorScheme.tertiarySystemBackground
        },
        contentColor: Color = AppleWidgetsTheme.colorScheme.label,
        actionColor: Color = AppleWidgetsTheme.colorScheme.accent,
    ): SnackbarColors = SnackbarColors(containerColor, contentColor, actionColor)
}

@Immutable
data class SnackbarColors(
    val containerColor: Color,
    val contentColor: Color,
    val actionColor: Color,
)
