package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.data.StudioStorage
import com.example.data.WardrobeCatalog
import com.example.model.BagAccessory
import com.example.model.BottomStyle
import com.example.model.BrowStyle
import com.example.model.DollPose
import com.example.model.DressStyle
import com.example.model.DressUpCategory
import com.example.model.GemStyle
import com.example.model.HairStyle
import com.example.model.HeadAccessory
import com.example.model.JewelryAccessory
import com.example.model.LashStyle
import com.example.model.LookState
import com.example.model.LookbookEntry
import com.example.model.MakeupCategory
import com.example.model.PhotoBackdrop
import com.example.model.PhotoFrameStyle
import com.example.model.PhotoScoreResult
import com.example.model.ShoeStyle
import com.example.model.StudioScreen
import com.example.model.StyleChallenge
import com.example.model.StyleTag
import com.example.model.TopStyle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

data class StudioUiState(
    val currentScreen: StudioScreen = StudioScreen.HOME,
    val backStack: List<StudioScreen> = emptyList(),
    val look: LookState = WardrobeCatalog.starterLook,
    val undoStack: List<LookState> = emptyList(),
    val stars: Int = 60,
    val challengeIndex: Int = 0,
    val hapticsEnabled: Boolean = true,
    val lookbook: List<LookbookEntry> = emptyList(),
    val makeupCategory: MakeupCategory = MakeupCategory.BLUSH,
    val dressUpCategory: DressUpCategory = DressUpCategory.HAIR,
    val selectedPose: DollPose = DollPose.SWEET_WAVE,
    val selectedBackdrop: PhotoBackdrop = PhotoBackdrop.STAGE,
    val selectedFrame: PhotoFrameStyle = PhotoFrameStyle.POLAROID,
    val bounceTrigger: Int = 0,
    val sparkleTrigger: Int = 0,
    val toastMessage: String? = null,
    val toastTrigger: Int = 0,
    val photoScoreResult: PhotoScoreResult? = null,
    val rewardedMakeupZones: Set<MakeupCategory> = emptySet(),
    val activeBrushProgress: Float = 0f,
) {
    val activeChallenge: StyleChallenge
        get() = WardrobeCatalog.challenges[challengeIndex % WardrobeCatalog.challenges.size]

    val currentTags: Set<StyleTag>
        get() = WardrobeCatalog.collectTags(look)

    val matchedChallengeTags: List<StyleTag>
        get() = activeChallenge.targetTags.filter { it in currentTags }

    val stylistRank: String
        get() = WardrobeCatalog.rankForStars(stars)
}

class StudioViewModel(application: Application) : AndroidViewModel(application) {

    private val storage = StudioStorage(application.applicationContext)

    private val _uiState = MutableStateFlow(
        StudioUiState(
            look = storage.loadCurrentLook(),
            stars = storage.loadStars(),
            challengeIndex = storage.loadChallengeIndex(),
            hapticsEnabled = storage.loadHapticsEnabled(),
            lookbook = storage.loadLookbook(),
        ),
    )
    val uiState: StateFlow<StudioUiState> = _uiState.asStateFlow()

    fun navigateTo(screen: StudioScreen) {
        _uiState.update { state ->
            if (state.currentScreen == screen) return@update state
            state.copy(
                currentScreen = screen,
                backStack = state.backStack + state.currentScreen,
                photoScoreResult = null,
                activeBrushProgress = 0f,
            )
        }
    }

    fun navigateBack() {
        _uiState.update { state ->
            if (state.photoScoreResult != null) {
                return@update state.copy(photoScoreResult = null)
            }
            val prev = state.backStack.lastOrNull() ?: StudioScreen.HOME
            state.copy(
                currentScreen = prev,
                backStack = if (state.backStack.isEmpty()) emptyList() else state.backStack.dropLast(1),
                activeBrushProgress = 0f,
            )
        }
    }

    fun toggleHaptics() {
        _uiState.update { state ->
            val next = !state.hapticsEnabled
            storage.saveHapticsEnabled(next)
            state.copy(hapticsEnabled = next)
        }
    }

    fun selectMakeupCategory(category: MakeupCategory) {
        _uiState.update { it.copy(makeupCategory = category, activeBrushProgress = 0f) }
    }

    fun selectDressUpCategory(category: DressUpCategory) {
        _uiState.update { it.copy(dressUpCategory = category) }
    }

    fun undo() {
        _uiState.update { state ->
            val prev = state.undoStack.lastOrNull() ?: return@update state
            storage.saveCurrentLook(prev)
            state.copy(
                look = prev,
                undoStack = state.undoStack.dropLast(1),
                bounceTrigger = state.bounceTrigger + 1,
            )
        }
    }

    private fun updateLook(
        pushUndo: Boolean = true,
        sparkle: Boolean = false,
        transform: (LookState) -> LookState,
    ) {
        _uiState.update { state ->
            val updated = transform(state.look)
            storage.saveCurrentLook(updated)
            state.copy(
                look = updated,
                undoStack = if (pushUndo) (state.undoStack + state.look).takeLast(12) else state.undoStack,
                bounceTrigger = state.bounceTrigger + 1,
                sparkleTrigger = if (sparkle) state.sparkleTrigger + 1 else state.sparkleTrigger,
            )
        }
    }

    private fun grantZoneRewardIfNew(zone: MakeupCategory, amount: Int = 10) {
        _uiState.update { state ->
            if (zone in state.rewardedMakeupZones) return@update state
            val nextStars = state.stars + amount
            storage.saveStars(nextStars)
            state.copy(
                stars = nextStars,
                rewardedMakeupZones = state.rewardedMakeupZones + zone,
                sparkleTrigger = state.sparkleTrigger + 1,
                toastMessage = "Gorgeous ${zone.label}! +$amount ★",
                toastTrigger = state.toastTrigger + 1,
            )
        }
    }

    fun selectSkin(id: String) = updateLook(sparkle = true) {
        it.copy(makeup = it.makeup.copy(skinId = id))
    }

    fun selectEyeColor(id: String) = updateLook(sparkle = true) {
        it.copy(makeup = it.makeup.copy(eyeColorId = id))
    }

    fun selectBrowStyle(style: BrowStyle) = updateLook {
        it.copy(makeup = it.makeup.copy(browStyle = style))
    }

    fun selectLashStyle(style: LashStyle) = updateLook(sparkle = true) {
        it.copy(makeup = it.makeup.copy(lashStyle = style))
    }

    fun selectShadowColor(id: String) {
        updateLook(sparkle = id != "none") {
            it.copy(
                makeup = it.makeup.copy(
                    shadowColorId = id,
                    shadowIntensity = if (id == "none") 0f else 0.72f,
                ),
            )
        }
        _uiState.update { it.copy(activeBrushProgress = if (id == "none") 0f else 0.72f) }
        if (id != "none") grantZoneRewardIfNew(MakeupCategory.SHADOW)
    }

    fun selectBlushColor(id: String) {
        updateLook(sparkle = id != "none") {
            it.copy(
                makeup = it.makeup.copy(
                    blushColorId = id,
                    blushIntensity = if (id == "none") 0f else 0.72f,
                ),
            )
        }
        _uiState.update { it.copy(activeBrushProgress = if (id == "none") 0f else 0.72f) }
        if (id != "none") grantZoneRewardIfNew(MakeupCategory.BLUSH)
    }

    fun selectLipColor(id: String) {
        updateLook(sparkle = id != "none") {
            it.copy(
                makeup = it.makeup.copy(
                    lipColorId = id,
                    lipIntensity = if (id == "none") 0f else 0.85f,
                ),
            )
        }
        _uiState.update { it.copy(activeBrushProgress = if (id == "none") 0f else 0.85f) }
        if (id != "none") grantZoneRewardIfNew(MakeupCategory.LIPS)
    }

    fun selectGemStyle(style: GemStyle) {
        updateLook(sparkle = style != GemStyle.NONE) {
            it.copy(makeup = it.makeup.copy(gemStyle = style))
        }
        if (style != GemStyle.NONE) grantZoneRewardIfNew(MakeupCategory.GEMS)
    }

    fun toggleLipGloss() = updateLook(sparkle = true) {
        it.copy(makeup = it.makeup.copy(glossyLips = !it.makeup.glossyLips))
    }

    fun strokeMakeupBrush(delta: Float = 0.14f) {
        val state = _uiState.value
        val category = state.makeupCategory
        when (category) {
            MakeupCategory.SHADOW -> {
                val activeId = if (state.look.makeup.shadowColorId == "none") "petal_pink" else state.look.makeup.shadowColorId
                val next = (state.look.makeup.shadowIntensity + delta).coerceIn(0f, 1f)
                updateLook(pushUndo = false, sparkle = next >= 0.98f && state.look.makeup.shadowIntensity < 0.98f) {
                    it.copy(makeup = it.makeup.copy(shadowColorId = activeId, shadowIntensity = next))
                }
                _uiState.update { it.copy(activeBrushProgress = next) }
                if (next >= 0.85f) grantZoneRewardIfNew(MakeupCategory.SHADOW, 15)
            }
            MakeupCategory.BLUSH -> {
                val activeId = if (state.look.makeup.blushColorId == "none") "baby_pink" else state.look.makeup.blushColorId
                val next = (state.look.makeup.blushIntensity + delta).coerceIn(0f, 1f)
                updateLook(pushUndo = false, sparkle = next >= 0.98f && state.look.makeup.blushIntensity < 0.98f) {
                    it.copy(makeup = it.makeup.copy(blushColorId = activeId, blushIntensity = next))
                }
                _uiState.update { it.copy(activeBrushProgress = next) }
                if (next >= 0.85f) grantZoneRewardIfNew(MakeupCategory.BLUSH, 15)
            }
            MakeupCategory.LIPS -> {
                val activeId = if (state.look.makeup.lipColorId == "none") "strawberry_gloss" else state.look.makeup.lipColorId
                val next = (state.look.makeup.lipIntensity + delta).coerceIn(0f, 1f)
                updateLook(pushUndo = false, sparkle = next >= 0.98f && state.look.makeup.lipIntensity < 0.98f) {
                    it.copy(makeup = it.makeup.copy(lipColorId = activeId, lipIntensity = next))
                }
                _uiState.update { it.copy(activeBrushProgress = next) }
                if (next >= 0.85f) grantZoneRewardIfNew(MakeupCategory.LIPS, 15)
            }
            else -> Unit
        }
    }

    fun resetMakeup() {
        updateLook(sparkle = false) {
            it.copy(
                makeup = it.makeup.copy(
                    shadowColorId = "none",
                    shadowIntensity = 0f,
                    blushColorId = "none",
                    blushIntensity = 0f,
                    lipColorId = "none",
                    lipIntensity = 0f,
                    gemStyle = GemStyle.NONE,
                ),
            )
        }
        _uiState.update {
            it.copy(
                activeBrushProgress = 0f,
                toastMessage = "Fresh clean face!",
                toastTrigger = it.toastTrigger + 1,
            )
        }
    }

    fun randomizeMakeup() {
        updateLook(sparkle = true) {
            it.copy(makeup = WardrobeCatalog.randomMakeup(it.makeup.skinId))
        }
        _uiState.update {
            it.copy(
                toastMessage = "Sparkly glam surprise!",
                toastTrigger = it.toastTrigger + 1,
            )
        }
    }

    fun selectHairStyle(style: HairStyle) = updateLook(sparkle = true) {
        it.copy(outfit = it.outfit.copy(hairStyle = style))
    }

    fun selectHairColor(id: String) = updateLook {
        it.copy(outfit = it.outfit.copy(hairColorId = id))
    }

    fun selectDress(style: DressStyle) = updateLook(sparkle = true) {
        it.copy(outfit = it.outfit.copy(dressStyle = style))
    }

    fun selectTop(style: TopStyle) = updateLook(sparkle = true) {
        it.copy(outfit = it.outfit.copy(dressStyle = DressStyle.NONE, topStyle = style))
    }

    fun selectBottom(style: BottomStyle) = updateLook(sparkle = true) {
        it.copy(outfit = it.outfit.copy(dressStyle = DressStyle.NONE, bottomStyle = style))
    }

    fun selectShoes(style: ShoeStyle) = updateLook {
        it.copy(outfit = it.outfit.copy(shoeStyle = style))
    }

    fun selectHeadAccessory(acc: HeadAccessory) = updateLook(sparkle = acc != HeadAccessory.NONE) {
        it.copy(outfit = it.outfit.copy(headAccessory = acc))
    }

    fun selectJewelry(acc: JewelryAccessory) = updateLook(sparkle = acc != JewelryAccessory.NONE) {
        it.copy(outfit = it.outfit.copy(jewelryAccessory = acc))
    }

    fun selectBag(acc: BagAccessory) = updateLook(sparkle = acc != BagAccessory.NONE) {
        it.copy(outfit = it.outfit.copy(bagAccessory = acc))
    }

    fun randomizeOutfit() {
        updateLook(sparkle = true) {
            it.copy(outfit = WardrobeCatalog.randomOutfit())
        }
        _uiState.update {
            it.copy(
                toastMessage = "Cute boutique shuffle!",
                toastTrigger = it.toastTrigger + 1,
            )
        }
    }

    fun selectPose(pose: DollPose) {
        _uiState.update { it.copy(selectedPose = pose, bounceTrigger = it.bounceTrigger + 1) }
    }

    fun selectBackdrop(backdrop: PhotoBackdrop) {
        _uiState.update { it.copy(selectedBackdrop = backdrop) }
    }

    fun selectFrame(frame: PhotoFrameStyle) {
        _uiState.update { it.copy(selectedFrame = frame) }
    }

    fun snapPhotoAndSave() {
        _uiState.update { state ->
            val matched = state.matchedChallengeTags
            val makeupBonus = state.look.makeup.completionCount.coerceAtMost(3)
            val rawStars = 2 + matched.size + (if (makeupBonus >= 2) 1 else 0)
            val starRating = rawStars.coerceIn(3, 5)
            val bonusStars = 20 + matched.size * 10 + makeupBonus * 5
            val compliment = when {
                matched.size >= 3 -> "Perfect ${state.activeChallenge.title} Star!"
                starRating == 5 -> "Runway Icon Perfection!"
                starRating == 4 -> "So Chic & Sparkly!"
                else -> "Adorable Boutique Look!"
            }

            val entry = LookbookEntry(
                id = UUID.randomUUID().toString(),
                title = state.activeChallenge.title,
                stars = starRating,
                timestampMs = System.currentTimeMillis(),
                look = state.look,
                backdrop = state.selectedBackdrop,
                pose = state.selectedPose,
                frame = state.selectedFrame,
            )
            val updatedBook = listOf(entry) + state.lookbook
            val updatedStars = state.stars + bonusStars
            storage.saveLookbook(updatedBook)
            storage.saveStars(updatedStars)

            state.copy(
                lookbook = updatedBook,
                stars = updatedStars,
                sparkleTrigger = state.sparkleTrigger + 1,
                photoScoreResult = PhotoScoreResult(
                    starRating = starRating,
                    bonusStars = bonusStars,
                    matchedTags = matched,
                    compliment = compliment,
                    entryId = entry.id,
                ),
            )
        }
    }

    fun quickSaveLook() {
        _uiState.update { state ->
            val entry = LookbookEntry(
                id = UUID.randomUUID().toString(),
                title = "${state.activeChallenge.title} Look",
                stars = (3 + state.matchedChallengeTags.size).coerceAtMost(5),
                timestampMs = System.currentTimeMillis(),
                look = state.look,
                backdrop = PhotoBackdrop.CLOSET,
                pose = state.selectedPose,
                frame = PhotoFrameStyle.POLAROID,
            )
            val updatedBook = listOf(entry) + state.lookbook
            storage.saveLookbook(updatedBook)
            state.copy(
                lookbook = updatedBook,
                sparkleTrigger = state.sparkleTrigger + 1,
                toastMessage = "Saved to your Lookbook!",
                toastTrigger = state.toastTrigger + 1,
            )
        }
    }

    fun dismissScoreAndNextChallenge() {
        _uiState.update { state ->
            val nextIdx = (state.challengeIndex + 1) % WardrobeCatalog.challenges.size
            storage.saveChallengeIndex(nextIdx)
            state.copy(
                challengeIndex = nextIdx,
                photoScoreResult = null,
                rewardedMakeupZones = emptySet(),
            )
        }
    }

    fun dismissScore() {
        _uiState.update { it.copy(photoScoreResult = null) }
    }

    fun loadLookbookEntry(entry: LookbookEntry) {
        updateLook(sparkle = true) { entry.look }
        _uiState.update {
            it.copy(
                selectedBackdrop = entry.backdrop,
                selectedPose = entry.pose,
                selectedFrame = entry.frame,
                toastMessage = "Loaded ${entry.title}!",
                toastTrigger = it.toastTrigger + 1,
            )
        }
    }

    fun deleteLookbookEntry(id: String) {
        _uiState.update { state ->
            val updated = state.lookbook.filterNot { it.id == id }
            storage.saveLookbook(updated)
            state.copy(lookbook = updated)
        }
    }

    fun clearToast() {
        _uiState.update { it.copy(toastMessage = null) }
    }
}
