package com.example.unimarket.domain

import com.example.unimarket.domain.model.Listing
import kotlinx.coroutines.flow.Flow

interface WishlistRepository {

    suspend fun addToWishlist(listingId: String)

    suspend fun removeFromWishlist(listingId: String)

    fun getWishlistListings(userId: String): Flow<List<Listing>>

    fun getWishlistIds(userId: String): Flow<Set<String>>
}