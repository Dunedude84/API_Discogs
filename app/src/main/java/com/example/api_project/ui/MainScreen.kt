package com.example.api_project.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.api_project.R
import com.example.api_project.data.Album
import com.example.api_project.ui.theme.API_projectTheme

@Composable
fun MainScreen(viewModel: VinylViewModel, onAlbumClick: (Album) -> Unit) {
    val albums by viewModel.albums.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        // Image de fond
        Image(
            painter = painterResource(id = R.drawable.vinyl_background),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(modifier = Modifier.fillMaxSize()) {
            // Image d'entête
            Box(modifier = Modifier.fillMaxWidth().height(150.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.vinyl_header),
                    contentDescription = "Header",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                UsernameSelector(
                    viewModel = viewModel,
                    modifier = Modifier.align(Alignment.Center).padding(8.dp)
                )
            }

            if (isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            } else if (error != null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = error ?: "Erreur inconnue", color = MaterialTheme.colorScheme.error)
                }
            } else {
                val groupedAlbums = albums.groupBy { 
                    it.artistName.firstOrNull()?.uppercaseChar() ?: '#'
                }.toSortedMap()

                // Grille défilable de 2 colonnes avec séparateurs
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(8.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    groupedAlbums.forEach { (initial, albumsForInitial) ->
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            Text(
                                text = "-$initial-",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 16.dp, horizontal = 8.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                        items(albumsForInitial) { album ->
                            AlbumVignette(album = album, onClick = { onAlbumClick(album) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UsernameSelector(
    viewModel: VinylViewModel,
    modifier: Modifier = Modifier
) {
    val selectedUsername by viewModel.selectedUsername.collectAsState()
    val availableUsernames = viewModel.availableUsernames

    UsernameSelectorContent(
        selectedUsername = selectedUsername,
        availableUsernames = availableUsernames,
        onUsernameSelected = { viewModel.setUsername(it) },
        modifier = modifier
    )
}

@Composable
fun UsernameSelectorContent(
    selectedUsername: String,
    availableUsernames: List<String>,
    onUsernameSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Choose your Discogs Database --->",
            color = Color.White,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
        Box {
            IconButton(onClick = { expanded = true }) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Select User",
                    tint = Color.White
                )
            }
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                availableUsernames.forEach { username ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = username,
                                fontWeight = if (username == selectedUsername) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        onClick = {
                            onUsernameSelected(username)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UsernameSelectorPreview() {
    API_projectTheme {
        Box(
            modifier = Modifier
                .background(Color.DarkGray)
                .padding(16.dp)
        ) {
            UsernameSelectorContent(
                selectedUsername = "mimi_vince",
                availableUsernames = listOf("mimi_vince", "Mym_Josch"),
                onUsernameSelected = {}
            )
        }
    }
}

@Composable
fun AlbumVignette(album: Album, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = album.imageUrl,
                contentDescription = "Pochette de ${album.collectionName}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = album.collectionName,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = album.artistName,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
