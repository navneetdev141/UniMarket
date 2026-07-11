package com.example.unimarket.data.repository

import com.example.unimarket.data.mapper.toDomain
import com.example.unimarket.data.mapper.toDto
import com.example.unimarket.data.remote.FirestoreService
import com.example.unimarket.domain.model.UserProfile
import com.example.unimarket.domain.UserRepository
import javax.inject.Inject


class UserRepositoryImpl @Inject constructor(
    private val firestoreService: FirestoreService
) : UserRepository {
    override suspend fun createProfile(profile: UserProfile) {
        firestoreService.createUserProfile(profile.toDto())
    }

    override suspend fun getProfile(userId: String): UserProfile {
         return firestoreService.getUserProfile(userId).toDomain()
    }

    override suspend fun updateProfile(profile: UserProfile) {
        firestoreService.updateUserProfile(profile.toDto())
    }
}