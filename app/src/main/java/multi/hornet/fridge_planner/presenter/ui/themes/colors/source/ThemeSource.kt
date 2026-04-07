package multi.hornet.fridge_planner.presenter.ui.themes.colors.source

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import multi.hornet.fridge_planner.presenter.ui.themes.colors.model.AccountsThemeColors
import multi.hornet.fridge_planner.presenter.ui.themes.colors.model.ThemeColors

val ColorSystem = staticCompositionLocalOf {
    ThemeColors(
        background = Brush.verticalGradient(colorStops = emptyArray()),
        backgroundReversed = Brush.verticalGradient(colorStops = emptyArray()),
        textColor = Color.Unspecified,
        buttonColor = Color.Unspecified,
        buttonGradientColor = Brush.horizontalGradient(colorStops = emptyArray()),
        contentColor = Color.Unspecified,
        itemWidgetColor = Brush.verticalGradient(colorStops = emptyArray())
    )
}
val AccountsThemeSystem = staticCompositionLocalOf {
    AccountsThemeColors(
        redAccount = Color.Unspecified
    )
}

@Composable
fun Theme(
    content: @Composable () -> Unit
){
    val lightColorSystem = ThemeColors(
        background = Brush.verticalGradient(
            colorStops = arrayOf(0.0f to Color(0xFF677FA9), 0.1f to Color(0xFF3FB6B0))
        ),
        backgroundReversed =  Brush.verticalGradient(
            colorStops = arrayOf(0.9f to Color(0xFF677FA9), 1f to Color(0xFF3FB6B0))
        ),
        textColor = Color.Black,
        buttonColor = Color(0xFFF6F6F6),
        buttonGradientColor = Brush.horizontalGradient(
            colorStops = arrayOf(0.0f to Color(0xFF3FB6B0), 1f to Color(0xFF677FA9))
        ),
        contentColor = Color.White,
        itemWidgetColor = Brush.horizontalGradient(
            colorStops = arrayOf(1f to Color(0xFFE1E1E1), 0.6f to Color(0xFFF6F6F6))
        )
    )
    val accountsColors = AccountsThemeColors(
        redAccount = Color(0xFF9E0000)
    )

    CompositionLocalProvider(
        ColorSystem provides lightColorSystem,
        AccountsThemeSystem provides accountsColors
    ) {
        content()
    }
}