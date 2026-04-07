package multi.hornet.fridge_planner.presenter.ui.config

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val LocalResponsiveConfig = compositionLocalOf {
    ResponsiveConfig(
        screenHeight = 0.dp,
        screenWidth = 0.dp,
        fontSizeScale = 0.sp
    )
}

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun ResponseUnits(
    content: @Composable () -> Unit
){
    val config = LocalConfiguration.current
    val responseConfig = ResponsiveConfig(
        screenWidth  = config.screenWidthDp.dp,
        screenHeight = config.screenHeightDp.dp,
        fontSizeScale = config.fontScale.sp
    )
    CompositionLocalProvider(
        LocalResponsiveConfig provides responseConfig
    ){
        content()
    }
}