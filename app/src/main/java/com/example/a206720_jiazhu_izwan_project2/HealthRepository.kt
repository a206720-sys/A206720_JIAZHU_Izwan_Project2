package com.example.a206720_jiazhu_izwan_project2

class HealthRepository(private val dao: HealthRecordDao) {
    val allRecords = dao.getAll()

    suspend fun insert(record: HealthRecord) {
        dao.insert(record)
    }
}