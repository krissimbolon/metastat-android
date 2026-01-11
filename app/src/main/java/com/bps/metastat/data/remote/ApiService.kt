package com.bps.metastat.data.remote

import com.bps.metastat.data.model.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): ApiResponse<LoginResponse>

    @GET("activities")
    suspend fun getActivities(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20,
        @Query("domainId") domainId: Long? = null,
        @Query("subjectId") subjectId: Long? = null,
        @Query("year") year: Int? = null,
        @Query("search") search: String? = null
    ): ApiResponse<PagedResponse<ActivityResponse>>

    @GET("activities/{id}")
    suspend fun getActivityDetail(@Path("id") id: Long): ApiResponse<ActivityResponse>
}
