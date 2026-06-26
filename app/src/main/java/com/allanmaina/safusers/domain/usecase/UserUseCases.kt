package com.allanmaina.safusers.domain.usecase

import com.allanmaina.safusers.domain.model.User
import com.allanmaina.safusers.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveUsersUseCase @Inject constructor(private val repo: UserRepository) {
    operator fun invoke(): Flow<List<User>> = repo.observeUsers()
}

class SearchUsersUseCase @Inject constructor(private val repo: UserRepository) {
    operator fun invoke(query: String): Flow<List<User>> = repo.searchUsers(query.trim())
}

class ObserveUserByIdUseCase @Inject constructor(private val repo: UserRepository) {
    operator fun invoke(id: String): Flow<User?> = repo.observeUserById(id)
}

class InitialImportUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(): Result<Unit> {
        if (repo.isImportCompleted()) return Result.success(Unit)
        return repo.performInitialImport()
    }
}
