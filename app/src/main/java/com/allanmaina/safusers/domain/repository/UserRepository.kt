package com.allanmaina.safusers.domain.repository

import com.allanmaina.safusers.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun observeUsers(): Flow<List<User>>

    fun searchUsers(query: String): Flow<List<User>>

    fun observeUserById(id: String): Flow<User?>

    suspend fun isImportCompleted(): Boolean

    suspend fun performInitialImport(): Result<Unit>
}
