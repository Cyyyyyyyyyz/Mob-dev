package com.pixelpulse.app

object ProductRepository {
    val products = listOf(
        Product(
            id = "starry-night",
            name = "Vincent Van Gogh - Starry Night",
            label = "VINCENT VAN GOGH\n-STARRY NIGHT",
            category = "GALLERY OF ABSTRACTS EDITION",
            description = "A premium abstract apparel piece inspired by Van Gogh's Starry Night, designed with soft everyday comfort and a bold gallery-grade back print.",
            price = "PHP 1,499",
            images = listOf(R.drawable.dashboard_chart_shop_starrynight, R.drawable.shop_starrynight)
        ),
        Product(
            id = "water-lilies",
            name = "Claude Monet - Water Lilies",
            label = "CLAUDE MONET\n-WATER LILIES",
            category = "GALLERY OF ABSTRACTS EDITION",
            description = "A clean white apparel silhouette paired with Monet-inspired color, built for quiet premium styling and lightweight comfort.",
            price = "PHP 1,499",
            images = listOf(R.drawable.fulldesign_waterlilies, R.drawable.front_waterlilies, R.drawable.back_waterlilies)
        ),
        Product(
            id = "weeping-woman",
            name = "Pablo Picasso - The Weeping Woman",
            label = "PABLO PICASSO\n-THE WEEPING WOMAN",
            category = "GALLERY OF ABSTRACTS EDITION",
            description = "A modern apparel piece using expressive Picasso-inspired artwork with the signature MomentPulse monochrome product treatment.",
            price = "PHP 1,499",
            images = listOf(R.drawable.fulldesign_weppingwomen, R.drawable.front_weppingwomen, R.drawable.back_weppingwomen)
        ),
        Product(
            id = "gaming-headset",
            name = "PixelPulse Black Gaming Headset",
            label = "BLACK GAMING\nHEADSET",
            category = "GAMING EDITION",
            description = "A black over-ear gaming headset with a flexible boom microphone, cushioned fit, and clean studio-style shell for focused play.",
            price = "PHP 2,299",
            images = listOf(
                R.drawable.product_headset_front,
                R.drawable.product_headset_angle,
                R.drawable.product_headset_side,
                R.drawable.product_headset_alt
            )
        ),
        Product(
            id = "mechanical-keyboard",
            name = "PixelPulse Mechanical Keyboard",
            label = "MECHANICAL\nKEYBOARD",
            category = "GAMING EDITION",
            description = "A compact black-and-white mechanical keyboard with a premium layout, crisp contrast keycaps, and responsive desk-ready control.",
            price = "PHP 3,499",
            images = listOf(R.drawable.product_keyboard_full)
        ),
        Product(
            id = "gaming-mice",
            name = "PixelPulse Aether Pro Mouse",
            label = "PIXELPULSE\nAETHER PRO",
            category = "GAMING EDITION",
            description = "A lightweight white gaming mouse with side controls, smooth glide pads, and multiple product angles for a complete build view.",
            price = "PHP 1,899",
            images = listOf(
                R.drawable.product_mouse_top,
                R.drawable.product_mouse_bottom,
                R.drawable.product_mouse_left,
                R.drawable.product_mouse_side
            )
        )
    )

    fun requireProduct(id: String?): Product {
        return products.firstOrNull { it.id == id } ?: products.first()
    }
}
