package com.example.unimarket.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.unimarket.domain.model.UserProfile
import com.example.unimarket.domain.UserRepository
import com.example.unimarket.utils.AppError
import com.example.unimarket.utils.AppErrorMapper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(private val userRepository: UserRepository) :
    ViewModel() {

    private val _profile = MutableStateFlow(UserProfile())
    val profile: StateFlow<UserProfile> = _profile

    private val _error = MutableStateFlow<AppError?>(null)
    val error: StateFlow<AppError?> = _error

    fun getProfile(userId: String) {
        viewModelScope.launch {
            try {
                _profile.value = userRepository.getProfile(userId)
            } catch (e: Exception) {
                _error.value = AppErrorMapper.map(e)
            }
        }
    }
}