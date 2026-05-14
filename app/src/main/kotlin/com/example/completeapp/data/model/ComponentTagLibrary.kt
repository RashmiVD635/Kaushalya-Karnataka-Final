package com.example.completeapp.data.model

object ComponentTagLibrary {

    val electronicsCategories = listOf(
        "Motherboard",
        "Screen/Display",
        "Battery",
        "Keyboard",
        "Hard Drive / SSD",
        "RAM / Memory",
        "Processor / CPU",
        "Cooling Fan"
    )

    val defaultTags = listOf(
        ComponentTag(
            id = "tag_mb_01",
            name = "Motherboard Repair/Replacement",
            category = "Motherboard",
            estimatedCostMin = 1500.0,
            estimatedCostMax = 5000.0,
            hasWarranty = true,
            defaultWarrantyMonths = 6
        ),
        ComponentTag(
            id = "tag_scr_01",
            name = "LCD/LED Screen Replacement",
            category = "Screen/Display",
            estimatedCostMin = 2000.0,
            estimatedCostMax = 8000.0,
            hasWarranty = true,
            defaultWarrantyMonths = 3
        ),
        ComponentTag(
            id = "tag_bat_01",
            name = "Battery Replacement",
            category = "Battery",
            estimatedCostMin = 800.0,
            estimatedCostMax = 3000.0,
            hasWarranty = true,
            defaultWarrantyMonths = 12
        ),
        ComponentTag(
            id = "tag_kb_01",
            name = "Keyboard Replacement",
            category = "Keyboard",
            estimatedCostMin = 500.0,
            estimatedCostMax = 2000.0,
            hasWarranty = true,
            defaultWarrantyMonths = 3
        ),
        ComponentTag(
            id = "tag_hdd_01",
            name = "SSD Upgrade",
            category = "Hard Drive / SSD",
            estimatedCostMin = 1500.0,
            estimatedCostMax = 6000.0,
            hasWarranty = true,
            defaultWarrantyMonths = 36
        ),
        ComponentTag(
            id = "tag_ram_01",
            name = "RAM Upgrade",
            category = "RAM / Memory",
            estimatedCostMin = 1000.0,
            estimatedCostMax = 4000.0,
            hasWarranty = true,
            defaultWarrantyMonths = 36
        ),
        ComponentTag(
            id = "tag_cpu_01",
            name = "CPU Thermal Paste Reapplication",
            category = "Processor / CPU",
            estimatedCostMin = 300.0,
            estimatedCostMax = 800.0,
            hasWarranty = false,
            defaultWarrantyMonths = 0
        ),
        ComponentTag(
            id = "tag_fan_01",
            name = "Cooling Fan Replacement",
            category = "Cooling Fan",
            estimatedCostMin = 400.0,
            estimatedCostMax = 1200.0,
            hasWarranty = true,
            defaultWarrantyMonths = 1
        )
    )
    
    fun getTagsByCategory(category: String): List<ComponentTag> {
        return defaultTags.filter { it.category == category }
    }
}
