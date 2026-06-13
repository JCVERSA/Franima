# FrAnime Android Project

## Structure du projet
Le projet suit une **Clean Architecture** avec les couches suivantes :
- `data/` : Implémentation des dépôts, API Retrofit (remote) et base de données Room (local).
- `domain/` : Modèles de données et interfaces des dépôts.
- `ui/` : Écrans Jetpack Compose, ViewModels et Thème.
- `worker/` : Tâches de fond pour les téléchargements via WorkManager.

## Technologies utilisées
- **Kotlin** & **Coroutines**
- **Jetpack Compose** (UI)
- **Hilt** (Injection de dépendances)
- **Retrofit** (Réseau)
- **Room** (Base de données locale)
- **Media3 ExoPlayer** (Lecture vidéo)
- **Coil** (Chargement d'images)

## Comment lancer le build
Pour générer les APKs localement :
```bash
cd android
./gradlew assembleDebug
```
Les APKs seront générés dans `android/app/build/outputs/apk/debug/`.

## Conventions de code
- Utilisation de **MVVM**.
- UI déclarative avec **Jetpack Compose**.
- Gestion des erreurs via `Result` dans les repositories.
- Injection de dépendances via **Hilt**.
