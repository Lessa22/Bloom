package com.example.bloom.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "discoveries")
data class Discovery(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: String,          // Firebase User ID
    val name: String,            // Nom identifié par l'IA
    val aiFact: String,          // Fait amusant (2 phrases)
    val imagePath: String,       // Chemin local de l'image
    val timestamp: Long = System.currentTimeMillis()
)