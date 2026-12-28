package com.matchmaker.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.matchmaker.app.ui.components.DayThemeBanner
import com.matchmaker.app.ui.components.SlotMachineTier
import com.matchmaker.shared.domain.model.WardrobeCategory
import com.matchmaker.shared.presentation.viewmodel.HomeViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    val state by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        if (state.showDayBanner) {
            DayThemeBanner(
                rule = state.todayRule,
                filterActive = state.filterByDayPalette,
                onToggleFilter = viewModel::toggleDayPaletteFilter
            )
        }

        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            val tierHeight = (maxHeight / 4f).coerceAtLeast(96.dp)
            Column(modifier = Modifier.fillMaxSize()) {
                SlotMachineTier(
                    title = "Hair",
                    items = state.hairItems,
                    selectedIndex = state.selectedHairIndex,
                    onSelectIndex = { viewModel.selectIndex(WardrobeCategory.HAIR, it) },
                    isLocked = WardrobeCategory.HAIR in state.lockedCategories,
                    onToggleLock = { viewModel.toggleLock(WardrobeCategory.HAIR) },
                    height = tierHeight,
                    hapticsEnabled = state.hapticsEnabled
                )
                SlotMachineTier(
                    title = "Top",
                    items = state.topItems,
                    selectedIndex = state.selectedTopIndex,
                    onSelectIndex = { viewModel.selectIndex(WardrobeCategory.TOP, it) },
                    isLocked = WardrobeCategory.TOP in state.lockedCategories,
                    onToggleLock = { viewModel.toggleLock(WardrobeCategory.TOP) },
                    height = tierHeight,
                    hapticsEnabled = state.hapticsEnabled
                )
                SlotMachineTier(
                    title = "Bottom",
                    items = state.bottomItems,
                    selectedIndex = state.selectedBottomIndex,
                    onSelectIndex = { viewModel.selectIndex(WardrobeCategory.BOTTOM, it) },
                    isLocked = WardrobeCategory.BOTTOM in state.lockedCategories,
                    onToggleLock = { viewModel.toggleLock(WardrobeCategory.BOTTOM) },
                    height = tierHeight,
                    hapticsEnabled = state.hapticsEnabled
                )
                SlotMachineTier(
                    title = "Shoes",
                    items = state.shoesItems,
                    selectedIndex = state.selectedShoesIndex,
                    onSelectIndex = { viewModel.selectIndex(WardrobeCategory.SHOES, it) },
                    isLocked = WardrobeCategory.SHOES in state.lockedCategories,
                    onToggleLock = { viewModel.toggleLock(WardrobeCategory.SHOES) },
                    height = tierHeight,
                    hapticsEnabled = state.hapticsEnabled,
                    showDivider = false
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = viewModel::shuffleAll,
                modifier = Modifier.weight(1f)
            ) {
                Text("Shuffle")
            }
            Button(
                onClick = { viewModel.saveCurrentOutfit("") },
                modifier = Modifier.weight(1f)
            ) {
                Text("Save Look")
            }
        }
    }
}
