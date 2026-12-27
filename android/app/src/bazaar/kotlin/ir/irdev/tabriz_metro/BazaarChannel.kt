package ir.irdev.tabriz_metro

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import com.farsitel.bazaar.updater.AutoUpdateResult
import com.farsitel.bazaar.updater.BazaarAutoUpdater
import com.farsitel.bazaar.updater.BazaarUpdater
import com.farsitel.bazaar.updater.InstallDownloadedUpdateResult
import com.farsitel.bazaar.updater.NewVersionStateResult

/**
 * Cafe Bazaar features: in-app update (BazaarUpdater SDK) and the Bazaar
 * intents for rating. Compiled only into the default and Bazaar builds
 * (`src/bazaar/kotlin`); the Myket build compiles the no-op from
 * `src/myket/kotlin` instead.
 */
object BazaarChannel {
    private const val BAZAAR_PACKAGE = "com.farsitel.bazaar"

    fun newVersionState(activity: Activity, onResult: (String?) -> Unit) {
        BazaarUpdater.getNewVersionState(activity) { answer: NewVersionStateResult ->
            onResult(answer.getState().name)
        }
    }

    fun updateApplication(activity: Activity): Boolean = try {
        BazaarUpdater.updateApplication(activity)
        true
    } catch (e: ActivityNotFoundException) {
        false
    }

    fun installDownloadedUpdate(activity: Activity, onResult: (Boolean) -> Unit) {
        BazaarUpdater.installDownloadedUpdate(activity) { answer: InstallDownloadedUpdateResult ->
            onResult(answer.isSuccess())
        }
    }

    fun autoUpdateState(activity: Activity, onResult: (String?) -> Unit) {
        BazaarAutoUpdater.getLastAutoUpdateState(activity) { answer: AutoUpdateResult ->
            onResult(answer.getState().name)
        }
    }

    fun enableAutoUpdate(activity: Activity): Boolean {
        BazaarAutoUpdater.enableAutoUpdate(activity)
        return true
    }

    /**
     * Opens the app page in Bazaar (ACTION_VIEW) or its review page (ACTION_EDIT),
     * as Bazaar's intent documentation describes. Returns false when Bazaar is absent.
     */
    fun openStorePage(activity: Activity, review: Boolean): Boolean {
        val action = if (review) Intent.ACTION_EDIT else Intent.ACTION_VIEW
        val intent = Intent(action, Uri.parse("bazaar://details?id=${activity.packageName}")).apply {
            setPackage(BAZAAR_PACKAGE)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            activity.startActivity(intent)
            true
        } catch (e: ActivityNotFoundException) {
            false
        }
    }
}
