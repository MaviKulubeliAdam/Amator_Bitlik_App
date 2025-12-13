package com.example.amator_bitlik.data.remote

import com.example.amator_bitlik.data.model.ListingDetailResponse
import com.example.amator_bitlik.data.model.ListingResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("wp-json/amator-bitlik/v1/listings")
    suspend fun getPublicListings(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 20
    ): ListingResponse

    @GET("wp-json/amator-bitlik/v1/listings/{id}")
    suspend fun getListingDetail(
        @Path("id") id: Int
    ): ListingDetailResponse
}

