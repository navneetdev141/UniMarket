package com.example.unimarket.DI

import com.example.unimarket.data.repository.ListingRepositoryImpl
import com.example.unimarket.data.repository.UserRepositoryImpl
import com.example.unimarket.data.repository.WishlistRepositoryImpl
import com.example.unimarket.domain.ListingRepository
import com.example.unimarket.domain.UserRepository
import com.example.unimarket.domain.WishlistRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindListingRepository(
        listingRepositoryImpl: ListingRepositoryImpl
    ): ListingRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(
        userRepositoryImpl: UserRepositoryImpl
    ): UserRepository

    @Binds
    @Singleton
    abstract fun bindWishlistRepository(
        wishlistRepositoryImpl: WishlistRepositoryImpl
    ): WishlistRepository
}
