package com.example.unimarket.data.mapper

import com.example.unimarket.data.remote.UserProfileDto
import com.example.unimarket.domain.model.UserProfile

fun UserProfileDto.toDomain() = UserProfile(
    userId = userId,
    name = name,
    email = email,
    phoneNumber = phoneNumber,
    profileImageUrl = profileImageUrl
)

fun UserProfile.toDto() = UserProfileDto(
    userId = userId,
    name = name,
    email = email,
    phoneNumber = phoneNumber,
    profileImageUrl = profileImageUrl
)