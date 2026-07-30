package com.example.api_project.data

data class ReleaseDetailResponse(
    val id: Long,
    val title: String,
    val country: String?,
    val released: String?,
    val notes: String?,
    val tracklist: List<Track>?
)

data class Track(
    val position: String,
    val title: String,
    val duration: String
)
