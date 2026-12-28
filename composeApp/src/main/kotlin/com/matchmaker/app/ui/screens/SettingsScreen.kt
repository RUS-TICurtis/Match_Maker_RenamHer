package com.matchmaker.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.matchmaker.shared.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(viewModel: SettingsViewModel) {
    val settings by viewModel.settings.collectAsState()
    var showClearWardrobeConfirm by remember { mutableStateOf(false) }
    var showResetConfirm by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Display & Matching", style = MaterialTheme.typography.titleMedium)
        SettingToggle("Show Day Color Banner", settings.showDayColorBanner) { checked ->
            viewModel.updateSettings { it.copy(showDayColorBanner = checked) }
        }
        SettingToggle("Haptics", settings.hapticsEnabled) { checked ->
            viewModel.updateSettings { it.copy(hapticsEnabled = checked) }
        }
        SettingToggle("Auto-Shuffle on Open", settings.autoShuffleOnOpen) { checked ->
            viewModel.updateSettings { it.copy(autoShuffleOnOpen = checked) }
        }
        SettingToggle("Show Category Tags", settings.showCategoryTags) { checked ->
            viewModel.updateSettings { it.copy(showCategoryTags = checked) }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Wardrobe Grid Columns", style = MaterialTheme.typography.bodyLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = settings.wardrobeColumns == 2,
                    onClick = { viewModel.updateSettings { it.copy(wardrobeColumns = 2) } },
                    label = { Text("2") }
                )
                FilterChip(
                    selected = settings.wardrobeColumns == 3,
                    onClick = { viewModel.updateSettings { it.copy(wardrobeColumns = 3) } },
                    label = { Text("3") }
                )
            }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
        Text("Safety & Media", style = MaterialTheme.typography.titleMedium)
        SettingToggle("Confirm Before Delete", settings.confirmBeforeDelete) { checked ->
            viewModel.updateSettings { it.copy(confirmBeforeDelete = checked) }
        }
        SettingToggle("Background Removal", settings.backgroundRemovalEnabled) { checked ->
            viewModel.updateSettings { it.copy(backgroundRemovalEnabled = checked) }
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
        Text("Wardrobe & Presets", style = MaterialTheme.typography.titleMedium)
        Text(
            text = "Starter presets are loaded from web URLs (not bundled in the APK). Clear them anytime to use only your own items.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedButton(
            onClick = { showClearWardrobeConfirm = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear Wardrobe Items (Start Empty)")
        }
        OutlinedButton(
            onClick = viewModel::loadStarterPresets,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Load Starter Presets")
        }
        Button(
            onClick = { showResetConfirm = true },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset All Data")
        }
    }

    if (showClearWardrobeConfirm) {
        AlertDialog(
            onDismissRequest = { showClearWardrobeConfirm = false },
            title = { Text("Clear all wardrobe items?") },
            text = { Text("This removes every item (including starter presets). Your wardrobe stays empty until you add your own items or tap Load Starter Presets.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.clearWardrobeItems()
                    showClearWardrobeConfirm = false
                }) { Text("Clear") }
            },
            dismissButton = {
                TextButton(onClick = { showClearWardrobeConfirm = false }) { Text("Cancel") }
            }
        )
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("Reset all data?") },
            text = { Text("This clears all wardrobe items, saved outfits, plans, and settings.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.clearAllData(restorePresets = false)
                    showResetConfirm = false
                }) { Text("Reset Empty") }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun SettingToggle(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
