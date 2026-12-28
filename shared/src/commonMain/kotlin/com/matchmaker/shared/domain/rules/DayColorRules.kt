package com.matchmaker.shared.domain.rules

import com.matchmaker.shared.domain.model.DayColorRule
import com.matchmaker.shared.domain.model.DayOfWeek
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime

object DayColorRules {
    val defaults: List<DayColorRule> = listOf(
        DayColorRule(
            day = DayOfWeek.MONDAY,
            colorName = "White & Silver",
            hexColors = listOf("#FFFFFF", "#E2E8F0", "#CBD5E1", "#F8FAFC"),
            meaning = "Purity, Clarity & Fresh Beginnings"
        ),
        DayColorRule(
            day = DayOfWeek.TUESDAY,
            colorName = "Pink & Rose",
            hexColors = listOf("#F43F5E", "#FB7185", "#FDA4AF", "#BE185D"),
            meaning = "Energy, Confidence & Passion"
        ),
        DayColorRule(
            day = DayOfWeek.WEDNESDAY,
            colorName = "Green & Emerald",
            hexColors = listOf("#10B981", "#34D399", "#059669", "#065F46"),
            meaning = "Growth, Balance & Communication"
        ),
        DayColorRule(
            day = DayOfWeek.THURSDAY,
            colorName = "Orange & Warm Yellow",
            hexColors = listOf("#F59E0B", "#F97316", "#FBBF24", "#D97706"),
            meaning = "Wisdom, Optimism & Creativity"
        ),
        DayColorRule(
            day = DayOfWeek.FRIDAY,
            colorName = "Light Blue & Cyan",
            hexColors = listOf("#0EA5E9", "#38BDF8", "#7DD3FC", "#0284C7"),
            meaning = "Harmony, Elegance & Social Connection"
        ),
        DayColorRule(
            day = DayOfWeek.SATURDAY,
            colorName = "Purple & Deep Charcoal",
            hexColors = listOf("#8B5CF6", "#A855F7", "#334155", "#1E293B"),
            meaning = "Rest, Mystery & Individual Expression"
        ),
        DayColorRule(
            day = DayOfWeek.SUNDAY,
            colorName = "Red & Gold",
            hexColors = listOf("#EF4444", "#DC2626", "#EAB308", "#B91C1C"),
            meaning = "Vitality, Leadership & Celebration"
        )
    )

    fun todayDayOfWeek(): DayOfWeek {
        val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
        return when (now.dayOfWeek) {
            kotlinx.datetime.DayOfWeek.MONDAY -> DayOfWeek.MONDAY
            kotlinx.datetime.DayOfWeek.TUESDAY -> DayOfWeek.TUESDAY
            kotlinx.datetime.DayOfWeek.WEDNESDAY -> DayOfWeek.WEDNESDAY
            kotlinx.datetime.DayOfWeek.THURSDAY -> DayOfWeek.THURSDAY
            kotlinx.datetime.DayOfWeek.FRIDAY -> DayOfWeek.FRIDAY
            kotlinx.datetime.DayOfWeek.SATURDAY -> DayOfWeek.SATURDAY
            kotlinx.datetime.DayOfWeek.SUNDAY -> DayOfWeek.SUNDAY
        }
    }

    fun getRule(day: DayOfWeek): DayColorRule {
        return defaults.firstOrNull { it.day == day } ?: defaults.first()
    }
}
