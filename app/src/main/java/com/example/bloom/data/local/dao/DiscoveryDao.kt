package com.example.bloom.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.bloom.data.local.entity.Discovery

@Dao
interface DiscoveryDao {

    @Insert
    suspend fun insert(discovery: Discovery): Long

    @Update
    suspend fun update(discovery: Discovery)

    @Delete
    suspend fun delete(discovery: Discovery)

    @Query("SELECT * FROM discoveries WHERE userId = :userId ORDER BY timestamp DESC")
    fun getAllDiscoveriesByUser(userId: String): LiveData<List<Discovery>>

    @Query("SELECT * FROM discoveries WHERE id = :id")
    suspend fun getDiscoveryById(id: Int): Discovery?

    @Query("DELETE FROM discoveries WHERE userId = :userId")
    suspend fun deleteAllByUser(userId: String)
}