package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.repository.TopAnimeRepository
import com.example.tubesapp.repository.TopMangaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SeachScreenViewModel(
    private val mangaRepository : TopMangaRepository,
    private val animeRepository: TopAnimeRepository
): ViewModel(){
    private val _mangaList = MutableStateFlow<List<TopManga>>(emptyList())
    private val _animeList = MutableStateFlow<List<TopAnime>>(emptyList())
    val mangaList : StateFlow<List<TopManga>> = _mangaList
    val animeList : StateFlow<List<TopAnime>> = _animeList
    init{
        fetchTopAnime()
        fetchTopManga()
    }
    fun fetchTopManga(){
        viewModelScope.launch{
            try{
                val result = mangaRepository.getTopManga()
                _mangaList.value = result
            } catch(e: Exception){
                e.printStackTrace()
                _mangaList.value=emptyList()
            }
        }
    }
    fun fetchTopAnime(){
        viewModelScope.launch {
            try{
                val result = animeRepository.getTopAnime()

                _animeList.value = result

            } catch (e: Exception){
                e.printStackTrace()
                _animeList.value = emptyList()
            }
        }
    }

}