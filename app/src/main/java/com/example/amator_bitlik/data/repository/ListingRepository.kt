package com.example.amator_bitlik.data.repository

import com.example.amator_bitlik.data.model.Listing
import com.example.amator_bitlik.data.remote.RetrofitClient

class ListingRepository {

    private val apiService = RetrofitClient.apiService

    suspend fun getPublicListings(page: Int = 1, perPage: Int = 20): Result<List<Listing>> {
        return try {
            val response = apiService.getPublicListings(page, perPage)
            if (response.success) {
                Result.success(response.data)
            } else {
                Result.failure(Exception("İlanlar yüklenemedi"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getListingDetail(id: Int): Result<Listing> {
        return try {
            val response = apiService.getListingDetail(id)
            if (response.success) {
                Result.success(response.data)
            } else {
                Result.failure(Exception("İlan detayı yüklenemedi"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

