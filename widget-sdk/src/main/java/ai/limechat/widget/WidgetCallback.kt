package ai.limechat.widget

/** Callback interface for widget events */
interface WidgetCallback {
    /** Called when the widget has finished loading */
    fun onLoaded()

    /** Called when the widget is closed */
    fun onClose()

    /**
     * Called when an error occurs
     * @param error The error that occurred
     */
    fun onError(error: WidgetError)

    /**
     * Called when a message is received from the widget
     * @param message The message data
     */
    fun onMessage(message: Map<String, Any?>)

    /**
     * Called when the conversation token changes
     * @param token The new conversation token
     */
    fun onConversationTokenChange(token: String) {}

    /**
     * Called when a product link is tapped, with `setNativeLinkHandling(true)`.
     * Return true if you opened it. Otherwise the SDK opens it in the browser.
     */
    fun onOpenLink(link: WidgetLink): Boolean = false

    /**
     * Called when the visitor taps the widget's back button (`widget-back`).
     * Return true if you handled it, for example by asking the visitor first.
     * Otherwise the SDK closes the widget, as before.
     */
    fun onBack(): Boolean = false
}
