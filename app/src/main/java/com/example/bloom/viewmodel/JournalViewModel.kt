package com.example.bloom.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.bloom.data.local.AppDatabase
import com.example.bloom.data.local.entity.Discovery
import com.example.bloom.data.repository.DiscoveryRepository
import kotlinx.coroutines.launch

class JournalViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DiscoveryRepository
    private val _currentUserId = MutableLiveData<String>()

    init {
        val dao = AppDatabase.getDatabase(application).discoveryDao()
        repository = DiscoveryRepository(dao)
    }

    fun setUserId(userId: String) {
        _currentUserId.value = userId
    }

    fun getDiscoveries(): LiveData<List<Discovery>> {
        val userId = _currentUserId.value ?: ""
        return repository.getAllDiscoveriesByUser(userId)
    }

    fun deleteDiscovery(discovery: Discovery) {
        viewModelScope.launch {
            repository.delete(discovery)
        }
    }

    fun insertDiscovery(discovery: Discovery, onComplete: (Long) -> Unit) {
        viewModelScope.launch {
            val id = repository.insert(discovery)
            onComplete(id)
        }
    }
}