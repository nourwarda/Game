package com.example.model

import androidx.compose.ui.graphics.Color

enum class StudioScreen {
    HOME,
    MAKEUP,
    DRESS_UP,
    PHOTO_SHOOT,
    LOOKBOOK,
}

enum class MakeupCategory(val label: String) {
    SKIN("Skin"),
    BROWS("Brows"),
    EYES("Eyes"),
    SHADOW("Shadow"),
    LASHES("Lashes"),
    BLUSH("Blush"),
    LIPS("Lips"),
    GEMS("Gems"),
}

enum class DressUpCategory(val label: String) {
    HAIR("Hair"),
    DRESS("Dresses"),
    TOP("Tops"),
    BOTTOM("Skirts"),
    SHOES("Shoes"),
    HEAD("Head"),
    JEWELRY("Jewelry"),
    BAG("Bags"),
}

enum class StyleTag(val label: String) {
    PINK("Pink"),
    PASTEL("Pastel"),
    SPARKLE("Sparkle"),
    CUTE_BOW("Cute Bow"),
    FLORAL("Floral"),
    ROYAL("Royal"),
    COZY("Cozy"),
    STARRY("Starry"),
    MINT("Mint"),
    GLOSSY("Glossy"),
}

enum class HairStyle(val id: String, val displayName: String, val tags: Set<StyleTag>) {
    PRINCESS_WAVES("waves", "Waves", setOf(StyleTag.ROYAL, StyleTag.PASTEL)),
    TWIN_TAILS("twintails", "Twin Tails", setOf(StyleTag.CUTE_BOW, StyleTag.PINK)),
    SWEET_BOB("bob", "Sweet Bob", setOf(StyleTag.COZY, StyleTag.PASTEL)),
    HIGH_BUN("bun", "Cloud Bun", setOf(StyleTag.ROYAL, StyleTag.FLORAL)),
    SIDE_PONY("pony", "Side Pony", setOf(StyleTag.PINK, StyleTag.SPARKLE)),
    BRAID_CROWN("braid", "Braid Crown", setOf(StyleTag.FLORAL, StyleTag.PASTEL)),
    CURLY_PUFFS("puffs", "Bouncy Puffs", setOf(StyleTag.COZY, StyleTag.PINK)),
    FAIRY_LONG("fairy", "Fairy Long", setOf(StyleTag.STARRY, StyleTag.SPARKLE)),
}

enum class LashStyle(val id: String, val displayName: String) {
    NATURAL("natural", "Soft"),
    DOLL("doll", "Doll"),
    WINGED("winged", "Winged"),
    GLITTER("glitter", "Sparkle"),
}

enum class BrowStyle(val id: String, val displayName: String) {
    SOFT("soft", "Soft"),
    ARCHED("arched", "Arched"),
    CUTE("cute", "Rounded"),
}

enum class GemStyle(val id: String, val displayName: String, val tags: Set<StyleTag>) {
    NONE("none", "Clean", emptySet()),
    PEARLS("pearls", "Pearls", setOf(StyleTag.ROYAL, StyleTag.SPARKLE)),
    HEARTS("hearts", "Hearts", setOf(StyleTag.PINK, StyleTag.GLOSSY)),
    STARS("stars", "Stars", setOf(StyleTag.STARRY, StyleTag.SPARKLE)),
    PETALS("petals", "Petals", setOf(StyleTag.FLORAL, StyleTag.PASTEL)),
}

enum class DressStyle(val id: String, val displayName: String, val primary: Color, val accent: Color, val tags: Set<StyleTag>) {
    NONE("none", "Mix & Match", Color.Transparent, Color.Transparent, emptySet()),
    STRAWBERRY_RIBBON("strawberry", "Berry Bow", Color(0xFFFF8DB3), Color(0xFFFFF4F7), setOf(StyleTag.PINK, StyleTag.CUTE_BOW, StyleTag.FLORAL)),
    STARLIGHT_TUTU("starlight", "Star Tutu", Color(0xFFBCA5FF), Color(0xFFFFE599), setOf(StyleTag.STARRY, StyleTag.SPARKLE, StyleTag.PASTEL)),
    MINT_TEA("mint_tea", "Mint Tea", Color(0xFF9AE8D2), Color(0xFFFFFBF2), setOf(StyleTag.MINT, StyleTag.FLORAL, StyleTag.PASTEL)),
    ROYAL_HEART("royal_heart", "Royal Gown", Color(0xFFE75C90), Color(0xFFFEDB7E), setOf(StyleTag.ROYAL, StyleTag.PINK, StyleTag.SPARKLE)),
    PEACH_FAIRY("peach_fairy", "Peach Fairy", Color(0xFFFFC1A1), Color(0xFFFFF0E6), setOf(StyleTag.FLORAL, StyleTag.PASTEL)),
    CLOUD_LOLITA("cloud_lolita", "Cloud Puff", Color(0xFFAAD8FF), Color(0xFFFFFFFF), setOf(StyleTag.CUTE_BOW, StyleTag.PASTEL, StyleTag.COZY)),
    BERRY_PINAFORE("pinafore", "Berry Plaid", Color(0xFFD96488), Color(0xFFFFF6F9), setOf(StyleTag.COZY, StyleTag.PINK)),
}

enum class TopStyle(val id: String, val displayName: String, val primary: Color, val accent: Color, val tags: Set<StyleTag>) {
    PUFF_BLOUSE("blouse", "Puff Blouse", Color(0xFFFFF4F8), Color(0xFFFF93B8), setOf(StyleTag.PINK, StyleTag.PASTEL)),
    HEART_SWEATER("sweater", "Heart Knit", Color(0xFFFFB2CE), Color(0xFFEA4C84), setOf(StyleTag.COZY, StyleTag.PINK)),
    SAILOR_TOP("sailor", "Sailor Top", Color(0xFF9AC5FF), Color(0xFFFFFFFF), setOf(StyleTag.CUTE_BOW, StyleTag.PASTEL)),
    MINT_CARDI("mint_cardi", "Mint Vest", Color(0xFF9CE6CF), Color(0xFFFFF8E6), setOf(StyleTag.MINT, StyleTag.COZY)),
    LAVENDER_HOODIE("hoodie", "Lilac Hoodie", Color(0xFFD3BEFF), Color(0xFFFFF3FA), setOf(StyleTag.COZY, StyleTag.PASTEL)),
    STAR_CROP("star_crop", "Star Tee", Color(0xFFFFE59D), Color(0xFFFF88B5), setOf(StyleTag.STARRY, StyleTag.SPARKLE)),
}

enum class BottomStyle(val id: String, val displayName: String, val primary: Color, val accent: Color, val tags: Set<StyleTag>) {
    PLEATED_PINK("pleated", "Pleated Pink", Color(0xFFFF92BA), Color(0xFFFFE2EC), setOf(StyleTag.PINK, StyleTag.CUTE_BOW)),
    TULLE_LILAC("tulle", "Tulle Skirt", Color(0xFFCBB1FF), Color(0xFFF4ECFF), setOf(StyleTag.PASTEL, StyleTag.SPARKLE)),
    STAR_NAVY("star_navy", "Starry Skirt", Color(0xFF6B6BB8), Color(0xFFFFE184), setOf(StyleTag.STARRY, StyleTag.ROYAL)),
    MINT_RUFFLE("mint_ruffle", "Mint Ruffle", Color(0xFF83DEC4), Color(0xFFFFFFFF), setOf(StyleTag.MINT, StyleTag.FLORAL)),
    DENIM_SHORTS("denim", "Bow Shorts", Color(0xFF8BB8E8), Color(0xFFFF93B8), setOf(StyleTag.COZY, StyleTag.CUTE_BOW)),
    PEACH_SKIRT("peach_skirt", "Peach Tier", Color(0xFFFFBFA0), Color(0xFFFFF0E4), setOf(StyleTag.FLORAL, StyleTag.PASTEL)),
}

enum class ShoeStyle(val id: String, val displayName: String, val primary: Color, val accent: Color, val tags: Set<StyleTag>) {
    MARY_JANE_PINK("mj_pink", "Pink Mary Jane", Color(0xFFEC5E93), Color(0xFFFFFFFF), setOf(StyleTag.PINK, StyleTag.CUTE_BOW)),
    BALLET_RIBBON("ballet", "Ribbon Flats", Color(0xFFFFC1D6), Color(0xFFFFF6F9), setOf(StyleTag.PASTEL, StyleTag.FLORAL)),
    CRYSTAL_HEELS("crystal", "Crystal Heels", Color(0xFFB9E3FF), Color(0xFFFFF3BA), setOf(StyleTag.ROYAL, StyleTag.SPARKLE)),
    FLUFFY_BOOTS("boots", "Cozy Boots", Color(0xFFE7B89C), Color(0xFFFFF8F2), setOf(StyleTag.COZY)),
    PASTEL_SNEAKERS("sneakers", "Cloud Kicks", Color(0xFFC8B6FF), Color(0xFFFFFFFF), setOf(StyleTag.PASTEL, StyleTag.STARRY)),
    MINT_LOAFERS("loafers", "Mint Loafers", Color(0xFF7FD9BF), Color(0xFFFEDB7E), setOf(StyleTag.MINT, StyleTag.ROYAL)),
}

enum class HeadAccessory(val id: String, val displayName: String, val tags: Set<StyleTag>) {
    NONE("none", "None", emptySet()),
    PINK_BOW("pink_bow", "Ribbon Bow", setOf(StyleTag.CUTE_BOW, StyleTag.PINK)),
    TIARA("tiara", "Gold Tiara", setOf(StyleTag.ROYAL, StyleTag.SPARKLE)),
    FLOWER_CROWN("flowers", "Flower Crown", setOf(StyleTag.FLORAL, StyleTag.PASTEL)),
    CAT_EARS("cat_ears", "Bunny Ears", setOf(StyleTag.PINK, StyleTag.COZY)),
    STAR_CLIPS("star_clips", "Star Clips", setOf(StyleTag.STARRY, StyleTag.SPARKLE)),
    BERET("beret", "Pearl Beret", setOf(StyleTag.COZY, StyleTag.PASTEL)),
}

enum class JewelryAccessory(val id: String, val displayName: String, val tags: Set<StyleTag>) {
    NONE("none", "None", emptySet()),
    PEARL_NECKLACE("pearls", "Pearls", setOf(StyleTag.ROYAL, StyleTag.PASTEL)),
    HEART_PENDANT("heart", "Heart Locket", setOf(StyleTag.PINK, StyleTag.SPARKLE)),
    STAR_CHOKER("star_choker", "Star Choker", setOf(StyleTag.STARRY, StyleTag.SPARKLE)),
    FLOWER_CHOKER("flower_choker", "Daisy Chain", setOf(StyleTag.FLORAL, StyleTag.MINT)),
    HEART_EARRINGS("earrings", "Gem Drops", setOf(StyleTag.SPARKLE, StyleTag.GLOSSY)),
}

enum class BagAccessory(val id: String, val displayName: String, val tags: Set<StyleTag>) {
    NONE("none", "None", emptySet()),
    HEART_PURSE("heart_purse", "Heart Purse", setOf(StyleTag.PINK, StyleTag.CUTE_BOW)),
    BUNNY_BAG("bunny_bag", "Bunny Bag", setOf(StyleTag.COZY, StyleTag.PASTEL)),
    STAR_WAND("star_wand", "Star Wand", setOf(StyleTag.STARRY, StyleTag.SPARKLE)),
    FLOWER_BASKET("basket", "Petal Tote", setOf(StyleTag.FLORAL, StyleTag.MINT)),
}

enum class DollPose(val id: String, val displayName: String) {
    SWEET_WAVE("wave", "Wave"),
    PRINCESS_TWIRL("twirl", "Twirl"),
    WINK_PEACE("wink", "Wink"),
    HEART_HANDS("heart", "Sweetheart"),
}

enum class PhotoBackdrop(val id: String, val displayName: String) {
    STAGE("stage", "Star Stage"),
    BOUTIQUE("boutique", "Boutique"),
    CLOSET("closet", "Closet"),
    VANITY("vanity", "Vanity"),
}

enum class PhotoFrameStyle(val id: String, val displayName: String) {
    POLAROID("polaroid", "Polaroid"),
    HEARTS("hearts", "Sweet Hearts"),
    GOLD_STAR("gold", "Golden Glam"),
    MAGAZINE("mag", "Cover Star"),
}

data class SwatchOption(
    val id: String,
    val name: String,
    val color: Color,
    val secondaryColor: Color = color,
    val tags: Set<StyleTag> = emptySet(),
)

data class MakeupState(
    val skinId: String = "porcelain",
    val eyeColorId: String = "berry_brown",
    val browStyle: BrowStyle = BrowStyle.SOFT,
    val shadowColorId: String = "none",
    val lashStyle: LashStyle = LashStyle.DOLL,
    val blushColorId: String = "none",
    val blushIntensity: Float = 0f,
    val lipColorId: String = "none",
    val lipIntensity: Float = 0f,
    val shadowIntensity: Float = 0f,
    val gemStyle: GemStyle = GemStyle.NONE,
    val glossyLips: Boolean = true,
) {
    val completionCount: Int
        get() {
            var count = 0
            if (shadowColorId != "none" && shadowIntensity >= 0.4f) count++
            if (blushColorId != "none" && blushIntensity >= 0.4f) count++
            if (lipColorId != "none" && lipIntensity >= 0.4f) count++
            if (gemStyle != GemStyle.NONE) count++
            return count
        }
}

data class OutfitState(
    val hairStyle: HairStyle = HairStyle.PRINCESS_WAVES,
    val hairColorId: String = "strawberry",
    val dressStyle: DressStyle = DressStyle.STRAWBERRY_RIBBON,
    val topStyle: TopStyle = TopStyle.PUFF_BLOUSE,
    val bottomStyle: BottomStyle = BottomStyle.PLEATED_PINK,
    val shoeStyle: ShoeStyle = ShoeStyle.MARY_JANE_PINK,
    val headAccessory: HeadAccessory = HeadAccessory.PINK_BOW,
    val jewelryAccessory: JewelryAccessory = JewelryAccessory.PEARL_NECKLACE,
    val bagAccessory: BagAccessory = BagAccessory.NONE,
)

data class LookState(
    val makeup: MakeupState = MakeupState(),
    val outfit: OutfitState = OutfitState(),
)

data class StyleChallenge(
    val id: String,
    val title: String,
    val subtitle: String,
    val targetTags: List<StyleTag>,
    val rewardStars: Int,
)

data class LookbookEntry(
    val id: String,
    val title: String,
    val stars: Int,
    val timestampMs: Long,
    val look: LookState,
    val backdrop: PhotoBackdrop,
    val pose: DollPose,
    val frame: PhotoFrameStyle,
)

data class PhotoScoreResult(
    val starRating: Int,
    val bonusStars: Int,
    val matchedTags: List<StyleTag>,
    val compliment: String,
    val entryId: String,
)
