package ir.irdev.tabriz_metro

import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

/**
 * Hosts the Flutter UI and bridges store features plus the live trip
 * notification. Store calls go through [BazaarChannel], which exists in a
 * Bazaar variant for the default and Bazaar builds and as a no-op for the
 * Myket build.
 */
class MainActivity : FlutterActivity() {
    private val channelName = "ir.irdev.tabriz_metro/bazaar"

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, channelName)
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "newVersionState" -> BazaarChannel.newVersionState(this) { state ->
                        result.success(state)
                    }
                    "updateApplication" ->
                        result.success(BazaarChannel.updateApplication(this))
                    "installDownloadedUpdate" ->
                        BazaarChannel.installDownloadedUpdate(this) { ok ->
                            result.success(ok)
                        }
                    "autoUpdateState" -> BazaarChannel.autoUpdateState(this) { state ->
                        result.success(state)
                    }
                    "enableAutoUpdate" ->
                        result.success(BazaarChannel.enableAutoUpdate(this))
                    "openRating" ->
                        result.success(BazaarChannel.openStorePage(this, review = false))
                    "openReview" ->
                        result.success(BazaarChannel.openStorePage(this, review = true))
                    else -> result.notImplemented()
                }
            }
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "ir.irdev.tabriz_metro/live")
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "supported" -> result.success(LiveTripNotification.isSupported())
                    "show" -> {
                        val args = call.arguments as? Map<*, *> ?: emptyMap<String, Any>()
                        LiveTripNotification.show(
                            context = this,
                            channelName = args["channelName"] as? String ?: "",
                            channelDescription = args["channelDescription"] as? String ?: "",
                            title = args["title"] as? String ?: "",
                            text = args["text"] as? String ?: "",
                            shortText = args["shortText"] as? String ?: "",
                            progress = (args["progress"] as? Number)?.toInt() ?: 0,
                            progressMax = (args["progressMax"] as? Number)?.toInt() ?: 100,
                            color = (args["color"] as? Number)?.toInt() ?: 0,
                            segments = intPairs(args["segments"]),
                            points = intPairs(args["points"]),
                        )
                        result.success(true)
                    }
                    "cancel" -> {
                        LiveTripNotification.cancel(this)
                        result.success(true)
                    }
                    else -> result.notImplemented()
                }
            }
    }

    /** Reads a list of [length, color] or [position, color] pairs from the channel. */
    private fun intPairs(value: Any?): List<IntArray> {
        val list = value as? List<*> ?: return emptyList()
        return list.mapNotNull { item ->
            val pair = item as? List<*> ?: return@mapNotNull null
            val a = (pair.getOrNull(0) as? Number)?.toInt() ?: return@mapNotNull null
            val b = (pair.getOrNull(1) as? Number)?.toInt() ?: return@mapNotNull null
            intArrayOf(a, b)
        }
    }
}
