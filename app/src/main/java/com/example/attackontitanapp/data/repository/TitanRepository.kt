package com.example.attackontitanapp.data.repository

import com.example.attackontitanapp.data.local.FavoriteDao
import com.example.attackontitanapp.data.local.FavoriteEntity
import com.example.attackontitanapp.data.remote.ApiService
import com.example.attackontitanapp.data.remote.Character
import kotlinx.coroutines.flow.Flow

class TitanRepository(
    private val apiService: ApiService,
    private val favoriteDao: FavoriteDao
) {


    suspend fun getCharacters(page: Int = 1) = apiService.getCharacters(page)

    suspend fun getCharacterById(id: Int) = apiService.getCharacterById(id)

    // Favorites
    fun getAllFavorites(): Flow<List<FavoriteEntity>> = favoriteDao.getAllFavorites()

    suspend fun isFavorite(id: Int): Boolean = favoriteDao.getFavoriteById(id) != null

    suspend fun addFavorite(character: Character) {
        val favorite = FavoriteEntity(
            id = character.id,
            name = character.name,
            img = character.img,
            species = character.species.firstOrNull() ?: "Unknown",
            status = character.status
        )
        favoriteDao.insertFavorite(favorite)
    }

    suspend fun removeFavorite(id: Int) {
        favoriteDao.deleteFavoriteById(id)
    }
}