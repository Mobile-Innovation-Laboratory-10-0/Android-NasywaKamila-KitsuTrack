package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.repository.ReadListRepository
import com.example.tubesapp.repository.TopMangaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MangaDetailsViewModel(
    private val mangaRepository : TopMangaRepository,
    private val readListRepository: ReadListRepository
) : ViewModel() {

    private val _manga = MutableStateFlow<TopManga?>(null)
    val manga: StateFlow<TopManga?> = _manga.asStateFlow()

    fun fetchMangaDetails(id: Int) {
        viewModelScope.launch {
            try {
                val result = mangaRepository.getMangaById(id)
                _manga.value = result
            } catch (e: Exception) {

            }
        }
    }

    fun toggleAddReadList(manga : TopManga, isInReadlist : Boolean){
        viewModelScope.launch {
            if(isInReadlist){
                readListRepository.removeFromReadList(manga.id)
            } else {
                readListRepository.addToReadList(manga)
            }
        }
    }

    fun checkIsInReadlist(id: Int): Flow<Boolean> = readListRepository.isInReadList(id)
}