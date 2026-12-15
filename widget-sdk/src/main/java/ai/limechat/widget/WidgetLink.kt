package ai.limechat.widget

import android.net.Uri

/** A link tapped in the widget, passed to [WidgetCallback.onOpenLink] */
data class WidgetLink(
    val url: Uri,
    val source: String?,
    val linkType: String?,
    val label: String?,
    val product: Product?
) {
    data class Product(
        val id: String?,
        val variantId: String?,
        val title: String?,
        val url: Uri?
    )

    internal companion object {
        /** null for anything but http(s) */
        fun from(message: Map<String, Any?>): WidgetLink? {
            val url = message.text("url")?.let(Uri::parse) ?: return null
            val scheme = url.scheme?.lowercase() ?: return null
            if (scheme != "http" && scheme != "https") return null
            return WidgetLink(
                url = url,
                source = message.text("source"),
                linkType = message.text("link_type"),
                label = message.text("label"),
                product = (message["product"] as? Map<*, *>)?.let {
                    Product(
                        id = it.text("product_id"),
                        variantId = it.text("variant_id"),
                        title = it.text("title"),
                        url = it.text("product_url")?.let(Uri::parse)
                    )
                }
            )
        }

        private fun Map<*, *>.text(key: String): String? = when (val value = this[key]) {
            is String -> value.ifEmpty { null }
            is Number -> value.toString()
            else -> null
        }
    }
}
