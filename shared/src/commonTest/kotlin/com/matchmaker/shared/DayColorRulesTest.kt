package com.matchmaker.shared

import com.matchmaker.shared.domain.model.DayOfWeek
import com.matchmaker.shared.domain.model.WardrobeCategory
import com.matchmaker.shared.domain.rules.DayColorRules
import com.matchmaker.shared.domain.rules.SeedWardrobeData
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DayColorRulesTest {
    @Test
    fun allSevenDaysHaveRules() {
        assertEquals(7, DayColorRules.defaults.size)
        DayOfWeek.entries.forEach { day ->
            val rule = DayColorRules.getRule(day)
            assertEquals(day, rule.day)
            assertTrue(rule.hexColors.isNotEmpty(), "Expected hex colors for $day")
        }
    }

    @Test
    fun seedDataCoversAllCategories() {
        val categories = SeedWardrobeData.initialItems.map { it.category }.toSet()
        WardrobeCategory.entries.forEach { category ->
            assertTrue(category in categories, "Missing seed items for $category")
        }
    }
}
