package com.example.unimarket.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.unimarket.data.ListingDao

@Database(entities = [ListingEntity::class,WishlistEntity::class], version = 8)
@TypeConverters(Converters::class)
abstract class ListingDatabase: RoomDatabase() {
    abstract fun listingDao(): ListingDao
    abstract fun wishlistDao(): WishlistDao
}