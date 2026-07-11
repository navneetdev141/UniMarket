package com.example.unimarket.data.repository

import com.example.unimarket.data.ListingDao
import com.example.unimarket.data.mapper.toDomain
import com.example.unimarket.data.mapper.toDto
import com.example.unimarket.data.mapper.toEntity
import com.example.unimarket.data.remote.FirestoreService
import com.example.unimarket.domain.model.Listing
import com.example.unimarket.domain.ListingRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject


class ListingRepositoryImpl @Inject constructor(
    private val listingDao: ListingDao,
    private val firestore: FirestoreService,
    private val auth: FirebaseAuth
) : ListingRepository {

    override fun getFilteredAndSortedListings(
        query: String,
        category: String?,
        sort: String,
        currentUserId: String
    ): Flow<List<Listing>> {
        return listingDao.searchAndFilter(query, category, currentUserId)
            .map { list ->
                val domainList = list.map { it.toDomain() }

                when (sort) {
                    "price_low" -> domainList.sortedBy { it.price }
                    "price_high" -> domainList.sortedByDescending { it.price }
                    else -> domainList.sortedByDescending { it.createdAt }
                }
            }
    }

    override fun getAllListings(): Flow<List<Listing>> {
        return listingDao.getAllListings()
            .map { list -> list.map { it.toDomain() } }
    }

    override fun getMyListings(userId: String): Flow<List<Listing>> {
        return listingDao.getMyListings(userId).map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun syncListings() {
        try {
            val remoteListings = firestore.getAllListings()
            listingDao.insertListings(remoteListings.map { it.toEntity() })
        } catch (_: Exception) {
            // Error syncing listings
        }
    }

    override suspend fun updateListing(listing: Listing) {
        listingDao.insertListing(listing.toEntity())
        firestore.updateListing(listing.toDto())
    }

    override suspend fun addListing(listing: Listing) {
        val userId = auth.currentUser?.uid
            ?: throw IllegalStateException("User not logged in")

        val id = UUID.randomUUID().toString()
        val newListing = listing.copy(
            id = id,
            userId = userId,
            createdAt = System.currentTimeMillis()
        )
        listingDao.insertListing(newListing.toEntity())
        firestore.addListing(newListing.toDto())
    }

    override suspend fun deleteListing(listing: Listing) {
        firestore.deleteListing(listing.id)
        listingDao.deleteListing(listing.toEntity())
    }

    override suspend fun deleteListingLocally(listingId: String) {
        listingDao.deleteById(listingId)
    }

    override suspend fun clearLocalListings() {
        listingDao.clearAll()
    }

    override fun getListingById(
        id: String
    ): Flow<Listing?> {

        return listingDao.getListingById(id)
            .map { it?.toDomain() }
    }

    override suspend fun markAsSold(listingId: String) {
        firestore.markListingAsSold(listingId)

        val entity = listingDao.getListingById(listingId).firstOrNull()
        entity?.let {
            listingDao.updateListing(it.copy(isSold = true, isActive = false))
        }
    }

    override suspend fun markAsActive(listingId: String) {
        firestore.markListingAsActive(listingId)

        val entity = listingDao.getListingById(listingId).firstOrNull()
        entity?.let {
            listingDao.updateListing(
                it.copy(isSold = false, isActive = true)
            )
        }
    }
}
