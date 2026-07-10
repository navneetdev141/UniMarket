package com.example.unimarket.presentation.components

import com.example.unimarket.domain.model.Listing
import com.example.unimarket.utils.AppError

sealed class ListingUiState {
    object Idle : ListingUiState()
    object Loading : ListingUiState()
    data class Success(val data: List<Listing>) : ListingUiState()
    data class Error(val error: AppError) : ListingUiState()
}