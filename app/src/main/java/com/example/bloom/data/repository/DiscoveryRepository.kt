package com.example.bloom.data.repository

import androidx.lifecycle.LiveData
import com.example.bloom.data.local.dao.DiscoveryDao
import com.example.bloom.data.local.entity.Discovery

class DiscoveryRepository(private val discoveryDao: DiscoveryDao) {

    fun getAllDiscoveriesByUser(userId: String): LiveData<List<Discovery>> {
        return discoveryDao.getAllDiscoveriesByUser(userId)
    }

    suspend fun insert(discovery: Discovery): Long {
        return discoveryDao.insert(discovery)
    }

    suspend fun delete(discovery: Discovery) {
        discoveryDao.delete(discovery)
    }

    suspend fun getDiscoveryById(id: Int): Discovery? {
        return discoveryDao.getDiscoveryById(id)
    }
}