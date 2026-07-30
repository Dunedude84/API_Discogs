package com.example.api_project.data

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DiscogsApi {
    @GET("users/{username}/collection/folders/0/releases")
    suspend fun getUserCollection(
        @Path("username") username: String,
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 100,
        @Query("sort") sort: String = "added",
        @Query("sort_order") sortOrder: String = "desc"
    ): DiscogsCollectionResponse

    @GET("releases/{release_id}")
    suspend fun getReleaseDetails(
        @Path("release_id") releaseId: Long
    ): ReleaseDetailResponse
}
