package com.example.attackontitanapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attackontitanapp.data.local.FavoriteEntity
import com.example.attackontitanapp.data.remote.Character
import com.example.attackontitanapp.data.repository.TitanRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TitanViewModel(private val repository: TitanRepository) : ViewModel() {

    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters.asStateFlow()

    private val _selectedCharacter = MutableStateFlow<Character?>(null)
    val selectedCharacter: StateFlow<Character?> = _selectedCharacter.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()


    private val _currentPage = MutableStateFlow(1)
    val currentPage: StateFlow<Int> = _currentPage.asStateFlow()

    private val _isLoadingMore = MutableStateFlow(false)
    val isLoadingMore: StateFlow<Boolean> = _isLoadingMore.asStateFlow()

    private val _hasMorePages = MutableStateFlow(true)
    val hasMorePages: StateFlow<Boolean> = _hasMorePages.asStateFlow()

    val favorites: StateFlow<List<FavoriteEntity>> = repository.getAllFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredCharacters: StateFlow<List<Character>> = combine(
        _characters,
        _searchQuery
    ) { chars, query ->
        if (query.isBlank()) chars
        else chars.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.species.any { species -> species.contains(query, ignoreCase = true) }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadCharacters()
    }

    fun loadCharacters() {
        viewModelScope.launch {
            _isLoading.value = true
            _currentPage.value = 1
            try {
                val response = repository.getCharacters(page = 1)
                _characters.value = response.results
                _hasMorePages.value = response.info.nextPage != null
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }


    fun loadMoreCharacters() {
        if (_isLoadingMore.value || !_hasMorePages.value) return

        viewModelScope.launch {
            _isLoadingMore.value = true
            try {
                val nextPage = _currentPage.value + 1
                val response = repository.getCharacters(page = nextPage)

                // Agregar los nuevos personajes a la lista existente
                _characters.value = _characters.value + response.results
                _currentPage.value = nextPage
                _hasMorePages.value = response.info.nextPage != null
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoadingMore.value = false
            }
        }
    }

    fun loadCharacterDetails(id: Int) {
        viewModelScope.launch {
            try {
                _selectedCharacter.value = repository.getCharacterById(id)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFavorite(character: Character) {
        viewModelScope.launch {
            if (repository.isFavorite(character.id)) {
                repository.removeFavorite(character.id)
            } else {
                repository.addFavorite(character)
            }
        }
    }

    suspend fun isFavorite(id: Int): Boolean {
        return repository.isFavorite(id)
    }

    fun removeFavoriteById(id: Int) {
        viewModelScope.launch {
            repository.removeFavorite(id)
        }
    }
}