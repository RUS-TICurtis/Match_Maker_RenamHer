package com.matchmaker.shared.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.matchmaker.shared.data.repository.MatchMakerRepository
import com.matchmaker.shared.domain.model.AppSettings
import com.matchmaker.shared.domain.model.DayColorRule
import com.matchmaker.shared.domain.model.PlannedOutfit
import com.matchmaker.shared.domain.model.SavedOutfit
import com.matchmaker.shared.domain.model.WardrobeCategory
import com.matchmaker.shared.domain.model.WardrobeItem
import com.matchmaker.shared.domain.rules.DayColorRules
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class WardrobeUiState(
    val items: List<WardrobeItem> = emptyList(),
    val selectedCategory: WardrobeCategory? = null,
    val columns: Int = 2,
    val showCategoryTags: Boolean = true
)

class WardrobeViewModel(private val repository: MatchMakerRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(WardrobeUiState())
    val uiState: StateFlow<WardrobeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.wardrobeItems.collect { items ->
                _uiState.update { it.copy(items = items) }
            }
        }
        viewModelScope.launch {
            repository.settings.collect { settings ->
                _uiState.update {
                    it.copy(
                        columns = settings.wardrobeColumns,
                        showCategoryTags = settings.showCategoryTags
                    )
                }
            }
        }
    }

    fun selectCategory(category: WardrobeCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun addItem(item: WardrobeItem) {
        viewModelScope.launch { repository.upsertWardrobeItem(item) }
    }

    fun toggleFavorite(item: WardrobeItem) {
        viewModelScope.launch { repository.upsertWardrobeItem(item.copy(isFavorite = !item.isFavorite)) }
    }

    fun deleteItem(id: String) {
        viewModelScope.launch { repository.deleteWardrobeItem(id) }
    }
}

class OutfitsViewModel(private val repository: MatchMakerRepository) : ViewModel() {
    private val _outfits = MutableStateFlow<List<SavedOutfit>>(emptyList())
    val outfits: StateFlow<List<SavedOutfit>> = _outfits.asStateFlow()

    init {
        viewModelScope.launch { repository.savedOutfits.collect { _outfits.value = it } }
    }

    fun deleteOutfit(id: String) {
        viewModelScope.launch { repository.deleteSavedOutfit(id) }
    }
}

class PlannerViewModel(private val repository: MatchMakerRepository) : ViewModel() {
    private val _plans = MutableStateFlow<List<PlannedOutfit>>(emptyList())
    val plans: StateFlow<List<PlannedOutfit>> = _plans.asStateFlow()

    init {
        viewModelScope.launch { repository.plannedOutfits.collect { _plans.value = it } }
    }

    fun upsertPlan(plan: PlannedOutfit) {
        viewModelScope.launch { repository.upsertPlannedOutfit(plan) }
    }

    fun deletePlan(id: String) {
        viewModelScope.launch { repository.deletePlannedOutfit(id) }
    }
}

class RulesViewModel : ViewModel() {
    val rules: StateFlow<List<DayColorRule>> = MutableStateFlow(DayColorRules.defaults)
    val todayRule: StateFlow<DayColorRule> = MutableStateFlow(
        DayColorRules.getRule(DayColorRules.todayDayOfWeek())
    )
}

class SettingsViewModel(private val repository: MatchMakerRepository) : ViewModel() {
    private val _settings = MutableStateFlow(AppSettings())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    init {
        viewModelScope.launch { repository.settings.collect { _settings.value = it } }
    }

    fun updateSettings(transform: (AppSettings) -> AppSettings) {
        val next = transform(_settings.value)
        _settings.value = next
        viewModelScope.launch { repository.saveSettings(next) }
    }

    fun clearWardrobeItems() {
        viewModelScope.launch { repository.clearWardrobeItems() }
    }

    fun loadStarterPresets() {
        viewModelScope.launch { repository.loadStarterPresets() }
    }

    fun clearAllData(restorePresets: Boolean = false) {
        viewModelScope.launch { repository.clearAllData(restorePresets) }
    }
}
