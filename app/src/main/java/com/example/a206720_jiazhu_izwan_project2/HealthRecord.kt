package com.example.a206720_jiazhu_izwan_project2

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_records")
data class HealthRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String = "",
    val water: String = "",
    val sleep: String = "",
    val exercise: String = ""
)
