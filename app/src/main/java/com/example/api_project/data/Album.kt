package com.example.api_project.data


data class DiscogsCollectionResponse(
    val pagination: Pagination,
    val releases: List<CollectionRelease>
)

data class Pagination(
    val per_page: Int,
    val items: Int,
    val page: Int,
    val pages: Int
)

data class CollectionRelease(
    val id: Long,
    val instance_id: Long,
    val date_added: String,
    val rating: Int,
    val basic_information: BasicInformation
)

data class BasicInformation(
    val id: Long,
    val title: String,
    val year: Int,
    val thumb: String,
    val cover_image: String,
    val formats: List<Format>,
    val labels: List<Label>,
    val artists: List<Artist>,
    val genres: List<String>?,
    val styles: List<String>?
)

data class Format(
    val name: String,
    val qty: String,
    val descriptions: List<String>?
)

data class Label(
    val name: String,
    val catno: String,
    val entity_type: String,
    val entity_type_name: String,
    val id: Long,
    val resource_url: String
)

data class Artist(
    val name: String,
    val id: Long,
    val resource_url: String
)

data class Album(
    val id: Long,
    val artistName: String,
    val collectionName: String,
    val imageUrl: String,
    val year: Int,
    val genres: String
)

fun CollectionRelease.toAlbum(): Album {
    return Album(
        id = this.id,
        artistName = this.basic_information.artists.firstOrNull()?.name?.replace(Regex("\\(\\d+\\)"), "")?.trim() ?: "Unknown Artist",
        collectionName = this.basic_information.title,
        imageUrl = this.basic_information.cover_image.takeIf { it.isNotEmpty() } ?: this.basic_information.thumb,
        year = this.basic_information.year,
        genres = this.basic_information.genres?.joinToString(", ") ?: "Unknown Genre"
    )
}
