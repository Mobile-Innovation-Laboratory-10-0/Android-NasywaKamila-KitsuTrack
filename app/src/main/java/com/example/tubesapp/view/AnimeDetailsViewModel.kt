package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.WatchList
import com.example.tubesapp.repository.TopAnimeRepository
import com.example.tubesapp.repository.WatchListRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

class AnimeDetailsViewModel(
    private val animeRepository: TopAnimeRepository,
    private val watchListRepository: WatchListRepository,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val _anime = MutableStateFlow<TopAnime?>(value = null)
    val anime : StateFlow<TopAnime?> = _anime.asStateFlow()

    fun fetchAnimeDetails(id: Int){
        viewModelScope.launch{
            try{
                val result = animeRepository.getAnimeById(id)
                _anime.value = result
            } catch(e: Exception){
                android.util.Log.e("ViewModelError", "Gagal fetch: ${e.message}")
            }
        }
    }

    fun toggleAddWatchList(anime: TopAnime, isInWatchList: Boolean){
        val uid = auth.currentUser?.uid ?: return

        viewModelScope.launch {
            if(isInWatchList){
                watchListRepository.removeFromWatchList(anime.id, uid)
            } else{
                val watchListItem = WatchList(
                    id = anime.id,
                    title = anime.title,
                    type = anime.type,
                    episodes = anime.episodes,
                    score = anime.score,
                    rank = anime.rank,
                    imageUrl = anime.imageUrl,
                    synopsis = anime.synopsis,
                    userId = uid
                )
                watchListRepository.addToWatchList(watchListItem)
            }
        }
    }

    fun checkIsInWatchList(id: Int): Flow<Boolean> {
        val uid = auth.currentUser?.uid
        return if (uid != null) {
            watchListRepository.isInWatchList(id, uid)
        } else {
            flowOf(false)
        }
    }
}