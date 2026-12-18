package com.example.data

import android.content.Context
import com.example.model.BagAccessory
import com.example.model.BottomStyle
import com.example.model.BrowStyle
import com.example.model.DollPose
import com.example.model.DressStyle
import com.example.model.GemStyle
import com.example.model.HairStyle
import com.example.model.HeadAccessory
import com.example.model.JewelryAccessory
import com.example.model.LashStyle
import com.example.model.LookState
import com.example.model.LookbookEntry
import com.example.model.MakeupState
import com.example.model.OutfitState
import com.example.model.PhotoBackdrop
import com.example.model.PhotoFrameStyle
import com.example.model.ShoeStyle
import com.example.model.TopStyle
import org.json.JSONArray
import org.json.JSONObject

class StudioStorage(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadStars(): Int = prefs.getInt(KEY_STARS, 60)

    fun saveStars(stars: Int) {
        prefs.edit().putInt(KEY_STARS, stars).apply()
    }

    fun loadChallengeIndex(): Int = prefs.getInt(KEY_CHALLENGE_INDEX, 0)

    fun saveChallengeIndex(index: Int) {
        prefs.edit().putInt(KEY_CHALLENGE_INDEX, index).apply()
    }

    fun loadHapticsEnabled(): Boolean = prefs.getBoolean(KEY_HAPTICS, true)

    fun saveHapticsEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_HAPTICS, enabled).apply()
    }

    fun loadCurrentLook(): LookState {
        val raw = prefs.getString(KEY_CURRENT_LOOK, null) ?: return WardrobeCatalog.starterLook
        return runCatching { decodeLook(JSONObject(raw)) }.getOrDefault(WardrobeCatalog.starterLook)
    }

    fun saveCurrentLook(look: LookState) {
        prefs.edit().putString(KEY_CURRENT_LOOK, encodeLook(look).toString()).apply()
    }

    fun loadLookbook(): List<LookbookEntry> {
        val raw = prefs.getString(KEY_LOOKBOOK, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        LookbookEntry(
                            id = obj.getString("id"),
                            title = obj.getString("title"),
                            stars = obj.optInt("stars", 5),
                            timestampMs = obj.optLong("ts", System.currentTimeMillis()),
                            look = decodeLook(obj.getJSONObject("look")),
                            backdrop = enumOrDefault(obj.optString("backdrop"), PhotoBackdrop.STAGE),
                            pose = enumOrDefault(obj.optString("pose"), DollPose.SWEET_WAVE),
                            frame = enumOrDefault(obj.optString("frame"), PhotoFrameStyle.POLAROID),
                        ),
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveLookbook(entries: List<LookbookEntry>) {
        val array = JSONArray()
        entries.take(30).forEach { entry ->
            array.put(
                JSONObject().apply {
                    put("id", entry.id)
                    put("title", entry.title)
                    put("stars", entry.stars)
                    put("ts", entry.timestampMs)
                    put("look", encodeLook(entry.look))
                    put("backdrop", entry.backdrop.name)
                    put("pose", entry.pose.name)
                    put("frame", entry.frame.name)
                },
            )
        }
        prefs.edit().putString(KEY_LOOKBOOK, array.toString()).apply()
    }

    private fun encodeLook(look: LookState): JSONObject = JSONObject().apply {
        put("skin", look.makeup.skinId)
        put("eye", look.makeup.eyeColorId)
        put("brow", look.makeup.browStyle.name)
        put("shadow", look.makeup.shadowColorId)
        put("shadowInt", look.makeup.shadowIntensity.toDouble())
        put("lash", look.makeup.lashStyle.name)
        put("blush", look.makeup.blushColorId)
        put("blushInt", look.makeup.blushIntensity.toDouble())
        put("lip", look.makeup.lipColorId)
        put("lipInt", look.makeup.lipIntensity.toDouble())
        put("gem", look.makeup.gemStyle.name)
        put("gloss", look.makeup.glossyLips)

        put("hair", look.outfit.hairStyle.name)
        put("hairColor", look.outfit.hairColorId)
        put("dress", look.outfit.dressStyle.name)
        put("top", look.outfit.topStyle.name)
        put("bottom", look.outfit.bottomStyle.name)
        put("shoe", look.outfit.shoeStyle.name)
        put("head", look.outfit.headAccessory.name)
        put("jewelry", look.outfit.jewelryAccessory.name)
        put("bag", look.outfit.bagAccessory.name)
    }

    private fun decodeLook(obj: JSONObject): LookState = LookState(
        makeup = MakeupState(
            skinId = obj.optString("skin", "porcelain"),
            eyeColorId = obj.optString("eye", "rose_eye"),
            browStyle = enumOrDefault(obj.optString("brow"), BrowStyle.SOFT),
            shadowColorId = obj.optString("shadow", "none"),
            shadowIntensity = obj.optDouble("shadowInt", 0.0).toFloat(),
            lashStyle = enumOrDefault(obj.optString("lash"), LashStyle.DOLL),
            blushColorId = obj.optString("blush", "none"),
            blushIntensity = obj.optDouble("blushInt", 0.0).toFloat(),
            lipColorId = obj.optString("lip", "none"),
            lipIntensity = obj.optDouble("lipInt", 0.0).toFloat(),
            gemStyle = enumOrDefault(obj.optString("gem"), GemStyle.NONE),
            glossyLips = obj.optBoolean("gloss", true),
        ),
        outfit = OutfitState(
            hairStyle = enumOrDefault(obj.optString("hair"), HairStyle.PRINCESS_WAVES),
            hairColorId = obj.optString("hairColor", "strawberry"),
            dressStyle = enumOrDefault(obj.optString("dress"), DressStyle.STRAWBERRY_RIBBON),
            topStyle = enumOrDefault(obj.optString("top"), TopStyle.PUFF_BLOUSE),
            bottomStyle = enumOrDefault(obj.optString("bottom"), BottomStyle.PLEATED_PINK),
            shoeStyle = enumOrDefault(obj.optString("shoe"), ShoeStyle.MARY_JANE_PINK),
            headAccessory = enumOrDefault(obj.optString("head"), HeadAccessory.PINK_BOW),
            jewelryAccessory = enumOrDefault(obj.optString("jewelry"), JewelryAccessory.PEARL_NECKLACE),
            bagAccessory = enumOrDefault(obj.optString("bag"), BagAccessory.NONE),
        ),
    )

    private inline fun <reified T : Enum<T>> enumOrDefault(name: String, default: T): T =
        enumValues<T>().find { it.name == name } ?: default

    companion object {
        private const val PREFS_NAME = "petal_pop_studio"
        private const val KEY_STARS = "stars"
        private const val KEY_CHALLENGE_INDEX = "challenge_index"
        private const val KEY_HAPTICS = "haptics_enabled"
        private const val KEY_CURRENT_LOOK = "current_look"
        private const val KEY_LOOKBOOK = "lookbook_entries"
    }
}
