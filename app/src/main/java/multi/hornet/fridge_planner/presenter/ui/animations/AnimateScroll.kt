package multi.hornet.fridge_planner.presenter.ui.animations

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

@Composable
fun Modifier.animateScroll(
    startActivityPause: Long,
    startPause: Long,
    endPause: Long,
    pixelsPerSecond: Int
): Modifier {
    val scrollState = rememberScrollState()
    LaunchedEffect(Unit) {
        delay(1000 * startActivityPause)
        while (true) {
            delay(1000 * startPause)
            while (scrollState.value < scrollState.maxValue) {
                scrollState.scrollTo(scrollState.value + 1)
                delay((1000 / pixelsPerSecond).toLong())
            }
            delay(endPause * 1000)
            scrollState.scrollTo(0)
        }
    }
    return this.horizontalScroll(scrollState)
}