package com.allanmaina.safusers.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.allanmaina.safusers.data.local.entities.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users ORDER BY last_name ASC, first_name ASC")
    fun observeAllUsers(): Flow<List<UserEntity>>

    @Query("""
        SELECT * FROM users
        WHERE first_name LIKE '%' || :query || '%'
           OR last_name  LIKE '%' || :query || '%'
           OR (first_name || ' ' || last_name) LIKE '%' || :query || '%'
           OR username   LIKE '%' || :query || '%'
           OR email      LIKE '%' || :query || '%'
           OR phone      LIKE '%' || :query || '%'
           OR city       LIKE '%' || :query || '%'
           OR country    LIKE '%' || :query || '%'
        ORDER BY last_name ASC, first_name ASC
    """)
    fun searchUsers(query: String): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUserById(id: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    fun observeUserById(id: String): Flow<UserEntity?>

    @Upsert
    suspend fun upsertUsers(users: List<UserEntity>)

    @Query("DELETE FROM users")
    suspend fun deleteAll()

    @Query("SELECT COUNT(*) FROM users")
    suspend fun count(): Int

    @Transaction
    suspend fun replaceAll(users: List<UserEntity>) {
        deleteAll()
        upsertUsers(users)
    }
}
