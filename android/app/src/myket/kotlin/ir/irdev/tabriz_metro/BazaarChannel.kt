package ir.irdev.tabriz_metro

import android.app.Activity

/**
 * Myket build: no Cafe Bazaar SDK and no Bazaar intents are compiled in.
 * Every call answers the same safe default as when Bazaar is absent.
 */
object BazaarChannel {
    fun newVersionState(activity: Activity, onResult: (String?) -> Unit) = onResult(null)

    fun updateApplication(activity: Activity): Boolean = false

    fun installDownloadedUpdate(activity: Activity, onResult: (Boolean) -> Unit) =
        onResult(false)

    fun autoUpdateState(activity: Activity, onResult: (String?) -> Unit) = onResult(null)

    fun enableAutoUpdate(activity: Activity): Boolean = false

    fun openStorePage(activity: Activity, review: Boolean): Boolean = false
}
