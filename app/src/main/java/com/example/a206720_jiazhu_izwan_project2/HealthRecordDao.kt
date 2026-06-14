package com.example.a206720_jiazhu_izwan_project2

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthRecordDao {
    @Insert
    suspend fun insert(record: HealthRecord)

    @Query("SELECT * FROM health_records ORDER BY id DESC")
    fun getAll(): Flow<List<HealthRecord>>
}