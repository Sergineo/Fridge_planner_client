package multi.hornet.fridge_planner.di

import android.app.Application
import com.example.resortweather.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.logger.Level

class FridgePlannerApp : Application() {
    override fun onCreate() {
        super.onCreate()

        GlobalContext.startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@FridgePlannerApp)
            modules(appModule)
        }
    }
}