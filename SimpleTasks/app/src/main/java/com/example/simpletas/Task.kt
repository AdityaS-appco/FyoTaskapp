package com.example.simpletas.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val details: String?,
    val createdAt: Long,
    val updatedAt: Long,
    val isDone: Boolean
)