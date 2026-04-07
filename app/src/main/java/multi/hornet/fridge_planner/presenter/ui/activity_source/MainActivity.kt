package multi.hornet.fridge_planner.presenter.ui.activity_source

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import multi.hornet.fridge_planner.presenter.nav.NavRoot
import multi.hornet.fridge_planner.presenter.ui.config.ResponseUnits
import multi.hornet.fridge_planner.presenter.ui.themes.colors.source.Theme
import multi.hornet.fridge_planner.presenter.view_model.ProductViewModel
import org.koin.androidx.compose.koinViewModel

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                lightScrim = android.graphics.Color.TRANSPARENT,
                darkScrim = android.graphics.Color.TRANSPARENT,
                detectDarkMode = {
                    resources.configuration.uiMode and
                        Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_NO
                },
            ),
            navigationBarStyle = SystemBarStyle.auto(
                lightScrim = android.graphics.Color.TRANSPARENT,
                darkScrim = android.graphics.Color.TRANSPARENT,
                detectDarkMode = {
                    resources.configuration.uiMode and
                            Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
                },
            )
        )
        setContent {
            Theme {
                ResponseUnits {
                    NavRoot()
                }
            }
        }
    }
}