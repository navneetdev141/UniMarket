package com.example.unimarket.presentation.auth

import com.example.unimarket.utils.AppError

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    object Success : AuthState()
    data class Error(val error: AppError) : AuthState()
}