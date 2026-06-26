package com.allanmaina.safusers.data.network.api

import com.allanmaina.safusers.data.network.dto.UserListResponseDto
import retrofit2.http.GET

interface UserApiService {
    @GET("antonmedv/json-examples/refs/heads/master/data_10mb.json")
    suspend fun getUsers(): UserListResponseDto
}