package com.allanmaina.safusers.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "users",
    indices = [
        Index(value = ["username"]),
        Index(value = ["email"]),
        Index(value = ["first_name"]),
        Index(value = ["last_name"]),
        Index(value = ["city"]),
        Index(value = ["country"]),
        Index(value = ["phone"]),
    ]
)
data class UserEntity(
    @PrimaryKey
    @ColumnInfo(name = "id") val id: String,

    // Core identity
    @ColumnInfo(name = "first_name") val firstName: String,
    @ColumnInfo(name = "last_name") val lastName: String,
    @ColumnInfo(name = "username") val username: String,
    @ColumnInfo(name = "email") val email: String,
    @ColumnInfo(name = "phone") val phone: String,
    @ColumnInfo(name = "avatar_url") val avatarUrl: String,
    @ColumnInfo(name = "gender") val gender: String,
    @ColumnInfo(name = "age") val age: Int,
    @ColumnInfo(name = "birth_date") val birthDate: String,
    @ColumnInfo(name = "bio") val bio: String?,
    @ColumnInfo(name = "verified") val verified: Boolean,
    @ColumnInfo(name = "premium") val premium: Boolean,
    @ColumnInfo(name = "balance") val balance: Double,
    @ColumnInfo(name = "currency") val currency: String,
    @ColumnInfo(name = "created_at") val createdAt: String,
    @ColumnInfo(name = "updated_at") val updatedAt: String?,
    @ColumnInfo(name = "deleted_at") val deletedAt: String?,

    // Address (denormalised from address object)
    @ColumnInfo(name = "street") val street: String,
    @ColumnInfo(name = "city") val city: String,
    @ColumnInfo(name = "state") val state: String,
    @ColumnInfo(name = "postal_code") val postalCode: String,
    @ColumnInfo(name = "country") val country: String,
    @ColumnInfo(name = "latitude") val latitude: Double?,
    @ColumnInfo(name = "longitude") val longitude: Double?,

    // Metadata (denormalised from metadata object)
    @ColumnInfo(name = "failed_attempts") val failedAttempts: Int,
    @ColumnInfo(name = "last_login") val lastLogin: String?,
    @ColumnInfo(name = "login_count") val loginCount: Int,
    @ColumnInfo(name = "referral_code") val referralCode: String,
    @ColumnInfo(name = "referred_by") val referredBy: String?,
    @ColumnInfo(name = "subscription_tier") val subscriptionTier: String,
    @ColumnInfo(name = "features_enabled") val featuresEnabled: String, // pipe-delimited

    // Preferences (denormalised)
    @ColumnInfo(name = "language") val language: String,
    @ColumnInfo(name = "theme") val theme: String,
    @ColumnInfo(name = "timezone") val timezone: String,

    // Notification preferences
    @ColumnInfo(name = "notify_email") val notifyEmail: Boolean,
    @ColumnInfo(name = "notify_push") val notifyPush: Boolean,
    @ColumnInfo(name = "notify_sms") val notifySms: Boolean,
    @ColumnInfo(name = "notify_in_app") val notifyInApp: Boolean,

    // Privacy settings
    @ColumnInfo(name = "profile_visible") val profileVisible: Boolean,
    @ColumnInfo(name = "show_email") val showEmail: Boolean,
    @ColumnInfo(name = "show_phone") val showPhone: Boolean,
    @ColumnInfo(name = "allow_indexing") val allowIndexing: Boolean,

    // Scores (denormalised from scores object)
    @ColumnInfo(name = "score_activity") val scoreActivity: Double,
    @ColumnInfo(name = "score_engagement") val scoreEngagement: Double,
    @ColumnInfo(name = "score_reliability") val scoreReliability: Double,
    @ColumnInfo(name = "score_trust") val scoreTrust: Double,

    // Tags — pipe-delimited list
    @ColumnInfo(name = "tags") val tags: String,
)
