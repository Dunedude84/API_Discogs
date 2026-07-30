# API Discogs — Android App

Application Android native qui interroge l'[API Discogs](https://www.discogs.com/developers) pour afficher et parcourir une collection de vinyles.

## Fonctionnalités

- **Sélecteur d'utilisateur** — bascule entre plusieurs collections Discogs
- **Collection en grille** — albums affichés sous forme de vignettes, groupés par initiale (A-Z)
- **Filtrage vinyle** — seuls les formats `Vinyl` sont affichés
- **Pagination** — toutes les pages de la collection sont chargées automatiquement
- **Détail d'un album** — pochette, artiste, genre, année, pays, date de sortie, notes, liste des pistes
- **Coup de cœur** — bouton "J'aime" avec notification Android
- **Navigation** — deux écrans (collection ←→ détail) avec Navigation Compose

## Stack technique

| Technologie | Usage |
|-------------|-------|
| **Kotlin** | Langage principal |
| **Jetpack Compose** | UI déclarative + Material 3 |
| **Navigation Compose** | Routage entre écrans |
| **Retrofit + OkHttp** | Client HTTP pour l'API Discogs |
| **Gson** | Désérialisation JSON |
| **Coil** | Chargement d'images (pochettes) |
| **ViewModel + StateFlow** | Architecture MVVM |
| **Gradle (Kotlin DSL)** | Build system |

## Endpoints Discogs utilisés

- `GET /users/{username}/collection/folders/0/releases` — récupération de la collection
- `GET /releases/{release_id}` — détails d'un album

## Captures d'écran

<!-- Ajoutez ici une capture de l'application (ex. `screenshots/main_screen.png`) -->

## Configuration minimale

- **Min SDK** : 24 (Android 7.0)
- **Target SDK** : 36
- **Kotlin** : 2.2.10
- **AGP** : 9.1.1

## Build & Run

```bash
git clone https://github.com/Dunedude84/API_Discogs.git
```

Ouvrez le projet dans **Android Studio**, laissez Gradle synchroniser, puis lancez sur un émulateur ou appareil physique.

> ⚠️ L'API Discogs est publique. Aucune clé d'API n'est nécessaire, mais le `User-Agent` doit être défini (déjà configuré dans `RetrofitInstance.kt`).

## Structure du projet

```
app/src/main/java/com/example/api_project/
├── MainActivity.kt          # Point d'entrée
├── data/
│   ├── Album.kt             # Modèles de données (DTO + domaine)
│   ├── DiscogsApi.kt        # Interface Retrofit
│   ├── ReleaseDetailResponse.kt  # DTO détails d'un album
│   └── RetrofitInstance.kt  # Configuration Retrofit/OkHttp
└── ui/
    ├── DetailScreen.kt      # Écran détail d'un album
    ├── MainScreen.kt        # Écran collection (grille + sélecteur)
    ├── Navigation.kt        # NavHost avec routes
    ├── VinylViewModel.kt    # ViewModel (StateFlow + coroutines)
    └── theme/               # Theme Material 3 personnalisé
```

## Auteur

**Vincent Lortie** — [GitHub](https://github.com/Dunedude84)
