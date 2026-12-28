package com.matchmaker.shared.domain.rules

import com.matchmaker.shared.domain.model.DayOfWeek
import com.matchmaker.shared.domain.model.WardrobeCategory
import com.matchmaker.shared.domain.model.WardrobeItem

object SeedWardrobeData {
    val initialItems: List<WardrobeItem> = listOf(
        // HAIR
        WardrobeItem(
            id = "hair-1",
            name = "Textured Crop Fade",
            category = WardrobeCategory.HAIR,
            primaryColor = "#1E293B",
            colorName = "Jet Black",
            imageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Short", "Clean", "Fade", "Casual"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY),
            isFavorite = true,
            createdAt = "2026-10-01"
        ),
        WardrobeItem(
            id = "hair-2",
            name = "Wavy Middle Part",
            category = WardrobeCategory.HAIR,
            primaryColor = "#334155",
            colorName = "Dark Brown",
            imageUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Medium", "Flow", "Wavy", "Smart Casual"),
            recommendedDays = listOf(DayOfWeek.THURSDAY, DayOfWeek.FRIDAY),
            createdAt = "2026-10-02"
        ),
        WardrobeItem(
            id = "hair-3",
            name = "Beanie / Buzz Look",
            category = WardrobeCategory.HAIR,
            primaryColor = "#64748B",
            colorName = "Heather Slate",
            imageUrl = "https://images.unsplash.com/photo-1539571696357-5a69c17a67c6?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Streetwear", "Casual", "Warm"),
            recommendedDays = listOf(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY),
            createdAt = "2026-10-05"
        ),
        // TOPS
        WardrobeItem(
            id = "top-1",
            name = "Crisp Oxford Shirt",
            category = WardrobeCategory.TOP,
            primaryColor = "#FFFFFF",
            colorName = "Pure White",
            imageUrl = "https://images.unsplash.com/photo-1602810318383-e386cc2a3ccf?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Button-down", "Formal", "Work", "Classic"),
            recommendedDays = listOf(DayOfWeek.MONDAY),
            isFavorite = true,
            createdAt = "2026-10-01"
        ),
        WardrobeItem(
            id = "top-2",
            name = "Heavyweight Boxy Tee",
            category = WardrobeCategory.TOP,
            primaryColor = "#CBD5E1",
            colorName = "Silver Grey",
            imageUrl = "https://images.unsplash.com/photo-1521572267360-ee0c2909d518?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Oversized", "Casual", "Minimalist"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.SATURDAY),
            createdAt = "2026-10-03"
        ),
        WardrobeItem(
            id = "top-3",
            name = "Sage Knit Overshirt",
            category = WardrobeCategory.TOP,
            primaryColor = "#10B981",
            colorName = "Sage Green",
            imageUrl = "https://images.unsplash.com/photo-1618354691373-d851c5c3a990?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Layering", "Earth Tone", "Smart Casual"),
            recommendedDays = listOf(DayOfWeek.WEDNESDAY),
            isFavorite = true,
            createdAt = "2026-10-04"
        ),
        WardrobeItem(
            id = "top-4",
            name = "Sky Blue Linen Shirt",
            category = WardrobeCategory.TOP,
            primaryColor = "#38BDF8",
            colorName = "Sky Blue",
            imageUrl = "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Linen", "Summer", "Relaxed", "Friday"),
            recommendedDays = listOf(DayOfWeek.FRIDAY),
            createdAt = "2026-10-06"
        ),
        WardrobeItem(
            id = "top-5",
            name = "Ruby Corduroy Jacket",
            category = WardrobeCategory.TOP,
            primaryColor = "#DC2626",
            colorName = "Crimson Red",
            imageUrl = "https://images.unsplash.com/photo-1551028719-00167b16eac5?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Jacket", "Bold", "Evening"),
            recommendedDays = listOf(DayOfWeek.SUNDAY, DayOfWeek.TUESDAY),
            createdAt = "2026-10-08"
        ),
        // BOTTOMS
        WardrobeItem(
            id = "bottom-1",
            name = "Pleated Tapered Trousers",
            category = WardrobeCategory.BOTTOM,
            primaryColor = "#334155",
            colorName = "Charcoal",
            imageUrl = "https://images.unsplash.com/photo-1624378439575-d8705ad7ae80?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Tailored", "Formal", "Work", "Comfort"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.THURSDAY),
            isFavorite = true,
            createdAt = "2026-10-01"
        ),
        WardrobeItem(
            id = "bottom-2",
            name = "Raw Selvedge Denim",
            category = WardrobeCategory.BOTTOM,
            primaryColor = "#1E3A8A",
            colorName = "Dark Indigo",
            imageUrl = "https://images.unsplash.com/photo-1542272604-787c3835535d?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Denim", "Straight Cut", "Casual", "Rugged"),
            recommendedDays = listOf(DayOfWeek.FRIDAY, DayOfWeek.SATURDAY),
            isFavorite = true,
            createdAt = "2026-10-02"
        ),
        WardrobeItem(
            id = "bottom-3",
            name = "Relaxed Ecru Chinos",
            category = WardrobeCategory.BOTTOM,
            primaryColor = "#F8FAFC",
            colorName = "Off White / Ecru",
            imageUrl = "https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Lightweight", "Minimal", "Clean", "Summer"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY),
            createdAt = "2026-10-05"
        ),
        WardrobeItem(
            id = "bottom-4",
            name = "Olive Cargo Trousers",
            category = WardrobeCategory.BOTTOM,
            primaryColor = "#065F46",
            colorName = "Deep Olive",
            imageUrl = "https://images.unsplash.com/photo-1517445312882-bc9910d016b7?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Utility", "Streetwear", "Loose Fit"),
            recommendedDays = listOf(DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY),
            createdAt = "2026-10-07"
        ),
        // SHOES
        WardrobeItem(
            id = "shoes-1",
            name = "Minimalist White Sneakers",
            category = WardrobeCategory.SHOES,
            primaryColor = "#FFFFFF",
            colorName = "Clean White",
            imageUrl = "https://images.unsplash.com/photo-1549298916-b41d501d3772?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Leather", "Everyday", "Versatile", "Low-top"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY),
            isFavorite = true,
            createdAt = "2026-10-01"
        ),
        WardrobeItem(
            id = "shoes-2",
            name = "Penny Loafers",
            category = WardrobeCategory.SHOES,
            primaryColor = "#78350F",
            colorName = "Cognac Brown",
            imageUrl = "https://images.unsplash.com/photo-1614252235316-8c857d38b5f4?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Leather", "Smart", "Office", "Dress"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.THURSDAY),
            createdAt = "2026-10-03"
        ),
        WardrobeItem(
            id = "shoes-3",
            name = "Suede Chelsea Boots",
            category = WardrobeCategory.SHOES,
            primaryColor = "#1E293B",
            colorName = "Black Suede",
            imageUrl = "https://images.unsplash.com/photo-1608256246200-53e635b5b65f?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Boots", "Sleek", "Evening", "Fall"),
            recommendedDays = listOf(DayOfWeek.TUESDAY, DayOfWeek.SATURDAY),
            isFavorite = true,
            createdAt = "2026-10-04"
        ),
        // ACCESSORIES
        WardrobeItem(
            id = "acc-1",
            name = "Minimal Chronograph Watch",
            category = WardrobeCategory.ACCESSORY,
            primaryColor = "#D4AF37",
            colorName = "Gold / Black Leather",
            imageUrl = "https://images.unsplash.com/photo-1524805444758-089113d48a6d?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Watch", "Classic", "Leather", "Gold"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY, DayOfWeek.FRIDAY),
            isFavorite = true,
            createdAt = "2026-10-02"
        ),
        WardrobeItem(
            id = "acc-2",
            name = "Tortoise Acetate Sunglasses",
            category = WardrobeCategory.ACCESSORY,
            primaryColor = "#78350F",
            colorName = "Amber Tortoise",
            imageUrl = "https://images.unsplash.com/photo-1511499767150-a48a237f0083?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Eyewear", "Summer", "Casual", "Chic"),
            recommendedDays = listOf(DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY),
            isFavorite = true,
            createdAt = "2026-10-05"
        ),
        WardrobeItem(
            id = "acc-3",
            name = "Italian Leather Crossbody Bag",
            category = WardrobeCategory.ACCESSORY,
            primaryColor = "#1E293B",
            colorName = "Midnight Black",
            imageUrl = "https://images.unsplash.com/photo-1548036328-c9fa89d128fa?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Bag", "Leather", "Utility", "Sleek"),
            recommendedDays = listOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY),
            createdAt = "2026-10-06"
        ),
        WardrobeItem(
            id = "acc-4",
            name = "Silver Herringbone Chain",
            category = WardrobeCategory.ACCESSORY,
            primaryColor = "#CBD5E1",
            colorName = "Sterling Silver",
            imageUrl = "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?w=600&auto=format&fit=crop&q=80",
            tags = listOf("Jewelry", "Silver", "Subtle", "Modern"),
            recommendedDays = listOf(DayOfWeek.TUESDAY, DayOfWeek.FRIDAY, DayOfWeek.SATURDAY),
            isFavorite = true,
            createdAt = "2026-10-08"
        )
    )
}
