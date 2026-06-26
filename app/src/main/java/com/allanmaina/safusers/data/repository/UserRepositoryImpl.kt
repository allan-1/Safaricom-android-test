package com.allanmaina.safusers.data.repository

import com.allanmaina.safusers.data.local.dao.UserDao
import com.allanmaina.safusers.data.local.prefs.ImportPreferences
import com.allanmaina.safusers.data.network.api.UserApiService
import com.allanmaina.safusers.domain.model.User
import com.allanmaina.safusers.domain.repository.UserRepository
import com.allanmaina.safusers.data.network.mappers.toDomain
import com.allanmaina.safusers.data.network.mappers.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val api: UserApiService,
    private val dao: UserDao,
    private val importPrefs: ImportPreferences,
) : UserRepository {

    override fun observeUsers(): Flow<List<User>> =
        dao.observeAllUsers().map { entities -> entities.map { it.toDomain() } }

    override fun searchUsers(query: String): Flow<List<User>> =
        dao.searchUsers(query).map { entities -> entities.map { it.toDomain() } }

    override fun observeUserById(id: String): Flow<User?> =
        dao.observeUserById(id).map { it?.toDomain() }

    override suspend fun isImportCompleted(): Boolean =
        importPrefs.isImportComplete.firstOrNull() ?: false

    override suspend fun performInitialImport(): Result<Unit> = runCatching {
        val response = api.getUsers()

        val entities = response.users.map { dto -> dto.toEntity() }

        dao.replaceAll(entities)

        importPrefs.markImportComplete()
    }
}
