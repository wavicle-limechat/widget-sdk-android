package ai.limechat.widget.internal

/** Events the widget page sends through the bridge, keyed by `event` (or `type`). */
internal object BridgeEvents {
    const val CLOSE_WIDGET = "close-widget"
    const val WIDGET_BACK = "widget-back"
    const val SET_CW_CONVERSATION = "set-cw-conversation"
    const val OPEN_URL = "open-url"

    fun nameOf(message: Map<String, Any?>): String =
        message["event"] as? String ?: message["type"] as? String ?: "unknown"
}
