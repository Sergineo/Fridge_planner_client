package multi.hornet.fridge_planner.presenter.ui.themes.colors.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Immutable
data class ThemeColors(
    val background: Brush,
    val backgroundReversed: Brush,
    val textColor: Color,
    val contentColor: Color,
    val buttonColor: Color,
    val buttonGradientColor: Brush,
    val itemWidgetColor: Brush
)