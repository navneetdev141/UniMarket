package com.example.unimarket.domain

import com.example.unimarket.domain.model.UserProfile

interface UserRepository {

    suspend fun createProfile(
        profile: UserProfile
    )
    suspend fun getProfile(
        userId: String
    ): UserProfile

    suspend fun updateProfile(
        profile: UserProfile
    )
}