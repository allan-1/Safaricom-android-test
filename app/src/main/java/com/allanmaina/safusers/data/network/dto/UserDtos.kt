package com.allanmaina.safusers.data.network.dto

import com.google.gson.annotations.SerializedName

data class UserListResponseDto(
    @SerializedName("users") val users: List<UserDto> = emptyList()
)

data class UserDto(
    @SerializedName("id")          val id: String,
    @SerializedName("first_name")  val firstName: String,
    @SerializedName("last_name")   val lastName: String,
    @SerializedName("username")    val username: String,
    @SerializedName("email")       val email: String,
    @SerializedName("phone")       val phone: String,
    @SerializedName("avatar_url")  val avatarUrl: String,
    @SerializedName("gender")      val gender: String,
    @SerializedName("age")         val age: Int,
    @SerializedName("birth_date")  val birthDate: String,
    @SerializedName("bio")         val bio: String?,
    @SerializedName("verified")    val verified: Boolean,
    @SerializedName("premium")     val premium: Boolean,
    @SerializedName("balance")     val balance: Double,
    @SerializedName("currency")    val currency: String,
    @SerializedName("created_at")  val createdAt: String,
    @SerializedName("updated_at")  val updatedAt: String?,
    @SerializedName("deleted_at")  val deletedAt: String?,
    @SerializedName("address")     val address: AddressDto,
    @SerializedName("metadata")    val metadata: MetadataDto,
    @SerializedName("preferences") val preferences: PreferencesDto,
    @SerializedName("scores")      val scores: ScoresDto,
    @SerializedName("tags")        val tags: List<String> = emptyList(),
)

data class AddressDto(
    @SerializedName("street")      val street: String,
    @SerializedName("city")        val city: String,
    @SerializedName("state")       val state: String,
    @SerializedName("postal_code") val postalCode: String,
    @SerializedName("country")     val country: String,
    @SerializedName("coordinates") val coordinates: CoordinatesDto?,
)

data class CoordinatesDto(
    @SerializedName("latitude")  val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
)

data class MetadataDto(
    @SerializedName("failed_attempts")    val failedAttempts: Int,
    @SerializedName("last_login")         val lastLogin: String?,
    @SerializedName("login_count")        val loginCount: Int,
    @SerializedName("referral_code")      val referralCode: String,
    @SerializedName("referred_by")        val referredBy: String?,
    @SerializedName("subscription_tier")  val subscriptionTier: String,
    @SerializedName("features_enabled")   val featuresEnabled: List<String> = emptyList(),
)

data class PreferencesDto(
    @SerializedName("language")      val language: String,
    @SerializedName("theme")         val theme: String,
    @SerializedName("timezone")      val timezone: String,
    @SerializedName("notifications") val notifications: NotificationsDto,
    @SerializedName("privacy")       val privacy: PrivacyDto,
)

data class NotificationsDto(
    @SerializedName("email")  val email: Boolean,
    @SerializedName("push")   val push: Boolean,
    @SerializedName("sms")    val sms: Boolean,
    @SerializedName("in_app") val inApp: Boolean,
)

data class PrivacyDto(
    @SerializedName("profile_visible") val profileVisible: Boolean,
    @SerializedName("show_email")      val showEmail: Boolean,
    @SerializedName("show_phone")      val showPhone: Boolean,
    @SerializedName("allow_indexing")  val allowIndexing: Boolean,
)

data class ScoresDto(
    @SerializedName("activity")    val activity: Double,
    @SerializedName("engagement")  val engagement: Double,
    @SerializedName("reliability") val reliability: Double,
    @SerializedName("trust")       val trust: Double,
)
