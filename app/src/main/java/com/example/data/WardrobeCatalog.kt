package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.BagAccessory
import com.example.model.BottomStyle
import com.example.model.DressStyle
import com.example.model.HeadAccessory
import com.example.model.JewelryAccessory
import com.example.model.LookState
import com.example.model.MakeupState
import com.example.model.OutfitState
import com.example.model.ShoeStyle
import com.example.model.StyleChallenge
import com.example.model.StyleTag
import com.example.model.SwatchOption
import com.example.model.TopStyle

object WardrobeCatalog {

    val skinTones = listOf(
        SwatchOption("porcelain", "Cream", Color(0xFFFFE6D8), Color(0xFFF7C9B4)),
        SwatchOption("peach", "Peach", Color(0xFFFFDBBE), Color(0xFFF0B490)),
        SwatchOption("honey", "Honey", Color(0xFFF0C196), Color(0xFFD69A6E)),
        SwatchOption("caramel", "Caramel", Color(0xFFD69C72), Color(0xFFB47850)),
        SwatchOption("cocoa", "Cocoa", Color(0xFFA76E4A), Color(0xFF814E31)),
        SwatchOption("espresso", "Mocha", Color(0xFF7D4D35), Color(0xFF5A3422)),
    )

    val hairColors = listOf(
        SwatchOption("strawberry", "Berry Pink", Color(0xFFF37AA8), Color(0xFFC84979), setOf(StyleTag.PINK)),
        SwatchOption("honey_blonde", "Honey", Color(0xFFF4CE7D), Color(0xFFC99944), setOf(StyleTag.PASTEL)),
        SwatchOption("lavender", "Lavender", Color(0xFFB89AF9), Color(0xFF8364CC), setOf(StyleTag.PASTEL, StyleTag.STARRY)),
        SwatchOption("choco", "Cocoa", Color(0xFF6B4232), Color(0xFF47291D), setOf(StyleTag.COZY)),
        SwatchOption("midnight", "Star Blue", Color(0xFF4B5591), Color(0xFF2D3361), setOf(StyleTag.STARRY, StyleTag.ROYAL)),
        SwatchOption("mint", "Mint Pop", Color(0xFF7ADBC0), Color(0xFF4BA891), setOf(StyleTag.MINT, StyleTag.PASTEL)),
        SwatchOption("peach", "Peach", Color(0xFFFFA985), Color(0xFFD47652), setOf(StyleTag.FLORAL)),
        SwatchOption("silver", "Snow", Color(0xFFE3E0F2), Color(0xFFAFA7C9), setOf(StyleTag.ROYAL, StyleTag.SPARKLE)),
        SwatchOption("rose_gold", "Rose Gold", Color(0xFFE89A91), Color(0xFFB96863), setOf(StyleTag.GLOSSY, StyleTag.PINK)),
        SwatchOption("cherry", "Ruby", Color(0xFFB83B5E), Color(0xFF7E203B), setOf(StyleTag.ROYAL)),
    )

    val eyeColors = listOf(
        SwatchOption("berry_brown", "Warm Cocoa", Color(0xFF734538), Color(0xFFC68B6B)),
        SwatchOption("sky", "Sky Blue", Color(0xFF5CA9E6), Color(0xFFB5E6FF)),
        SwatchOption("violet", "Violet", Color(0xFF9C72E8), Color(0xFFE2C9FF), setOf(StyleTag.STARRY)),
        SwatchOption("mint_eye", "Sea Mint", Color(0xFF4CC9A7), Color(0xFFB8F5E3), setOf(StyleTag.MINT)),
        SwatchOption("rose_eye", "Sakura", Color(0xFFE86A9C), Color(0xFFFFC5DA), setOf(StyleTag.PINK)),
        SwatchOption("amber", "Golden", Color(0xFFD69429), Color(0xFFFFDF8A), setOf(StyleTag.SPARKLE)),
    )

    val shadowColors = listOf(
        SwatchOption("none", "Clean", Color(0xFFFFF4F8), Color(0xFFFFF4F8)),
        SwatchOption("petal_pink", "Petal", Color(0xFFFF88B5), Color(0xFFFFD5E6), setOf(StyleTag.PINK, StyleTag.FLORAL)),
        SwatchOption("lilac_shimmer", "Lilac", Color(0xFFB896FF), Color(0xFFEBE0FF), setOf(StyleTag.PASTEL, StyleTag.SPARKLE)),
        SwatchOption("peach_glow", "Peach", Color(0xFFFFAB82), Color(0xFFFFE0CE), setOf(StyleTag.PASTEL)),
        SwatchOption("champagne", "Gold", Color(0xFFF3C65F), Color(0xFFFFF2C2), setOf(StyleTag.SPARKLE, StyleTag.ROYAL)),
        SwatchOption("mint_spark", "Mint", Color(0xFF75DEBE), Color(0xFFD9F9EE), setOf(StyleTag.MINT)),
        SwatchOption("sky_dream", "Cloud", Color(0xFF8CC5FF), Color(0xFFDFF0FF), setOf(StyleTag.STARRY)),
        SwatchOption("berry_glam", "Berry", Color(0xFFD14F85), Color(0xFFFFBAD6), setOf(StyleTag.ROYAL, StyleTag.PINK)),
    )

    val blushColors = listOf(
        SwatchOption("none", "Clean", Color(0xFFFFF4F8), Color(0xFFFFF4F8)),
        SwatchOption("baby_pink", "Baby Pink", Color(0xFFFF8FB6), Color(0xFFFFC6DA), setOf(StyleTag.PINK, StyleTag.PASTEL)),
        SwatchOption("coral_kiss", "Peach Pop", Color(0xFFFF9A7D), Color(0xFFFFCEBF), setOf(StyleTag.FLORAL)),
        SwatchOption("rose_flush", "Rose", Color(0xFFEB6490), Color(0xFFFFA8C5), setOf(StyleTag.ROYAL)),
        SwatchOption("berry_pop", "Berry", Color(0xFFD64F7B), Color(0xFFF797B8), setOf(StyleTag.PINK)),
        SwatchOption("lavender_tint", "Lilac Blush", Color(0xFFCFA1F8), Color(0xFFECD8FF), setOf(StyleTag.STARRY, StyleTag.PASTEL)),
        SwatchOption("apricot", "Apricot", Color(0xFFFFB285), Color(0xFFFFDBC4), setOf(StyleTag.COZY)),
    )

    val lipColors = listOf(
        SwatchOption("none", "Natural", Color(0xFFFFE6EC), Color(0xFFFFE6EC)),
        SwatchOption("strawberry_gloss", "Strawberry", Color(0xFFEF5084), Color(0xFFFFAEC8), setOf(StyleTag.PINK, StyleTag.GLOSSY)),
        SwatchOption("petal_nude", "Rose Tea", Color(0xFFD97E8A), Color(0xFFF8BFC7), setOf(StyleTag.COZY, StyleTag.GLOSSY)),
        SwatchOption("coral_peach", "Peach Gloss", Color(0xFFF57D69), Color(0xFFFFC2B8), setOf(StyleTag.FLORAL, StyleTag.GLOSSY)),
        SwatchOption("cherry_pop", "Cherry", Color(0xFFC72B56), Color(0xFFFF7AA2), setOf(StyleTag.ROYAL, StyleTag.GLOSSY)),
        SwatchOption("cotton_candy", "Cotton", Color(0xFFFF83B6), Color(0xFFFFCEE2), setOf(StyleTag.PASTEL, StyleTag.PINK)),
        SwatchOption("plum_berry", "Plum", Color(0xFF9E4474), Color(0xFFE09AC0), setOf(StyleTag.STARRY)),
        SwatchOption("honey_gloss", "Honey", Color(0xFFE58C6E), Color(0xFFFFD1BF), setOf(StyleTag.SPARKLE, StyleTag.GLOSSY)),
    )

    val challenges = listOf(
        StyleChallenge(
            id = "strawberry_picnic",
            title = "Strawberry Picnic",
            subtitle = "Sweet pink bows & glossy blush!",
            targetTags = listOf(StyleTag.PINK, StyleTag.CUTE_BOW, StyleTag.GLOSSY),
            rewardStars = 45,
        ),
        StyleChallenge(
            id = "starlight_ball",
            title = "Starlight Ball",
            subtitle = "Sparkly gems & starry glam!",
            targetTags = listOf(StyleTag.STARRY, StyleTag.SPARKLE, StyleTag.ROYAL),
            rewardStars = 55,
        ),
        StyleChallenge(
            id = "mint_tea_party",
            title = "Mint Tea Party",
            subtitle = "Fresh mint with floral charm!",
            targetTags = listOf(StyleTag.MINT, StyleTag.FLORAL, StyleTag.PASTEL),
            rewardStars = 50,
        ),
        StyleChallenge(
            id = "cozy_cafe",
            title = "Cozy Bakery Date",
            subtitle = "Soft knits, curls & warm tones!",
            targetTags = listOf(StyleTag.COZY, StyleTag.PASTEL, StyleTag.CUTE_BOW),
            rewardStars = 45,
        ),
        StyleChallenge(
            id = "fairy_blossom",
            title = "Blossom Fairy",
            subtitle = "Dreamy petals & shimmering glow!",
            targetTags = listOf(StyleTag.FLORAL, StyleTag.SPARKLE, StyleTag.PASTEL),
            rewardStars = 55,
        ),
    )

    fun skinById(id: String): SwatchOption = skinTones.find { it.id == id } ?: skinTones.first()
    fun hairColorById(id: String): SwatchOption = hairColors.find { it.id == id } ?: hairColors.first()
    fun eyeColorById(id: String): SwatchOption = eyeColors.find { it.id == id } ?: eyeColors.first()
    fun shadowById(id: String): SwatchOption = shadowColors.find { it.id == id } ?: shadowColors.first()
    fun blushById(id: String): SwatchOption = blushColors.find { it.id == id } ?: blushColors.first()
    fun lipById(id: String): SwatchOption = lipColors.find { it.id == id } ?: lipColors.first()

    fun collectTags(look: LookState): Set<StyleTag> = buildSet {
        addAll(look.outfit.hairStyle.tags)
        addAll(hairColorById(look.outfit.hairColorId).tags)
        if (look.outfit.dressStyle != DressStyle.NONE) {
            addAll(look.outfit.dressStyle.tags)
        } else {
            addAll(look.outfit.topStyle.tags)
            addAll(look.outfit.bottomStyle.tags)
        }
        addAll(look.outfit.shoeStyle.tags)
        addAll(look.outfit.headAccessory.tags)
        addAll(look.outfit.jewelryAccessory.tags)
        addAll(look.outfit.bagAccessory.tags)
        if (look.makeup.shadowColorId != "none" && look.makeup.shadowIntensity >= 0.35f) {
            addAll(shadowById(look.makeup.shadowColorId).tags)
        }
        if (look.makeup.blushColorId != "none" && look.makeup.blushIntensity >= 0.35f) {
            addAll(blushById(look.makeup.blushColorId).tags)
        }
        if (look.makeup.lipColorId != "none" && look.makeup.lipIntensity >= 0.35f) {
            addAll(lipById(look.makeup.lipColorId).tags)
            if (look.makeup.glossyLips) add(StyleTag.GLOSSY)
        }
        addAll(look.makeup.gemStyle.tags)
    }

    fun rankForStars(stars: Int): String = when {
        stars >= 600 -> "Couture Queen"
        stars >= 350 -> "Runway Icon"
        stars >= 200 -> "Glam Star"
        stars >= 100 -> "Ribbon Artist"
        stars >= 40 -> "Sweet Stylist"
        else -> "Rising Star"
    }

    fun randomMakeup(currentSkinId: String): MakeupState = MakeupState(
        skinId = currentSkinId,
        eyeColorId = eyeColors.random().id,
        browStyle = com.example.model.BrowStyle.entries.random(),
        shadowColorId = shadowColors.drop(1).random().id,
        shadowIntensity = 0.85f,
        lashStyle = com.example.model.LashStyle.entries.random(),
        blushColorId = blushColors.drop(1).random().id,
        blushIntensity = 0.8f,
        lipColorId = lipColors.drop(1).random().id,
        lipIntensity = 0.9f,
        gemStyle = com.example.model.GemStyle.entries.random(),
        glossyLips = true,
    )

    fun randomOutfit(): OutfitState {
        val useDress = (0..10).random() <= 6
        return OutfitState(
            hairStyle = com.example.model.HairStyle.entries.random(),
            hairColorId = hairColors.random().id,
            dressStyle = if (useDress) DressStyle.entries.filter { it != DressStyle.NONE }.random() else DressStyle.NONE,
            topStyle = TopStyle.entries.random(),
            bottomStyle = BottomStyle.entries.random(),
            shoeStyle = ShoeStyle.entries.random(),
            headAccessory = HeadAccessory.entries.random(),
            jewelryAccessory = JewelryAccessory.entries.random(),
            bagAccessory = BagAccessory.entries.random(),
        )
    }

    val starterLook = LookState(
        makeup = MakeupState(
            skinId = "porcelain",
            eyeColorId = "rose_eye",
            shadowColorId = "petal_pink",
            shadowIntensity = 0.65f,
            blushColorId = "baby_pink",
            blushIntensity = 0.72f,
            lipColorId = "strawberry_gloss",
            lipIntensity = 0.82f,
            gemStyle = com.example.model.GemStyle.NONE,
            glossyLips = true,
        ),
        outfit = OutfitState(
            hairStyle = com.example.model.HairStyle.PRINCESS_WAVES,
            hairColorId = "strawberry",
            dressStyle = DressStyle.STRAWBERRY_RIBBON,
            shoeStyle = ShoeStyle.MARY_JANE_PINK,
            headAccessory = HeadAccessory.PINK_BOW,
            jewelryAccessory = JewelryAccessory.PEARL_NECKLACE,
            bagAccessory = BagAccessory.HEART_PURSE,
        ),
    )
}
