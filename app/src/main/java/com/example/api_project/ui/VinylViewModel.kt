package com.example.api_project.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api_project.data.Album
import com.example.api_project.data.CollectionRelease
import com.example.api_project.data.ReleaseDetailResponse
import com.example.api_project.data.RetrofitInstance
import com.example.api_project.data.toAlbum
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VinylViewModel : ViewModel() {

    private val _albums = MutableStateFlow<List<Album>>(emptyList())
    val albums: StateFlow<List<Album>> = _albums

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _selectedAlbum = MutableStateFlow<Album?>(null)
    val selectedAlbum: StateFlow<Album?> = _selectedAlbum

    private val _releaseDetails = MutableStateFlow<ReleaseDetailResponse?>(null)
    val releaseDetails: StateFlow<ReleaseDetailResponse?> = _releaseDetails

    private val _isDetailsLoading = MutableStateFlow(false)
    val isDetailsLoading: StateFlow<Boolean> = _isDetailsLoading

    private val _detailsError = MutableStateFlow<String?>(null)
    val detailsError: StateFlow<String?> = _detailsError

    private val _selectedUsername = MutableStateFlow("mimi_vince")
    val selectedUsername: StateFlow<String> = _selectedUsername

    val availableUsernames = listOf("mimi_vince", "Mym_Josch")

    init {
        fetchAlbums()
    }

    fun setUsername(username: String) {
        _selectedUsername.value = username
        fetchAlbums()
    }

    private fun fetchAlbums() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                var currentPage = 1
                var totalPages = 1
                val allReleases = mutableListOf<CollectionRelease>()

                do {
                    val response = RetrofitInstance.api.getUserCollection(
                        username = _selectedUsername.value,
                        page = currentPage,
                        perPage = 100,
                        sort = "artist",
                        sortOrder = "asc"
                    )
                    allReleases.addAll(response.releases)
                    totalPages = response.pagination.pages
                    currentPage++
                } while (currentPage <= totalPages)

                _albums.value = allReleases
                    .filter { release ->
                        release.basic_information.formats.any { format ->
                            format.name.equals("Vinyl", ignoreCase = true)
                        }
                    }
                    .map { it.toAlbum() }
                    .sortedBy { it.artistName.uppercase() }
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Erreur de chargement: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun selectAlbum(album: Album) {
        _selectedAlbum.value = album
        fetchReleaseDetails(album.id)
    }

    private fun fetchReleaseDetails(releaseId: Long) {
        viewModelScope.launch {
            _isDetailsLoading.value = true
            _detailsError.value = null
            _releaseDetails.value = null
            try {
                val details = RetrofitInstance.api.getReleaseDetails(releaseId)
                _releaseDetails.value = details
            } catch (e: Exception) {
                _detailsError.value = "Erreur de chargement des détails: ${e.message}"
            } finally {
                _isDetailsLoading.value = false
            }
        }
    }
}
