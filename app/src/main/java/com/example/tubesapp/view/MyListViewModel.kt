package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.repository.ReadListRepository
import com.example.tubesapp.repository.WatchListRepository
import com.example.tubesapp.mapper.toReadListEntity
import com.example.tubesapp.mapper.toWatchList
import com.google.firebase.auth.FirebaseAuth // Tambahkan import ini
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MyListViewModel(
    private val readListRepository: ReadListRepository,
    private val watchListRepository: WatchListRepository,
    private val auth: FirebaseAuth
) : ViewModel() {

    private val currentUid: String? get() = auth.currentUser?.uid

    val readList: StateFlow<List<TopManga>> = (currentUid?.let { uid ->
        readListRepository.getAllReadList(uid)
    } ?: flowOf(emptyList()))
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleAddReadList(manga: TopManga, isInReadlist: Boolean) {
        val uid = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            if (isInReadlist) {
                readListRepository.removeFromReadList(manga.id, uid) // Oper uid
            } else {
                readListRepository.addToReadList(manga.toReadListEntity(uid)) // Gunakan mapper + uid
            }
        }
    }

    fun checkIsInReadlist(id: Int): Flow<Boolean> {
        val uid = auth.currentUser?.uid
        return if (uid != null) readListRepository.isInReadList(id, uid) else flowOf(false) //
    }

    val watchList: StateFlow<List<TopAnime>> = (currentUid?.let { uid ->
        watchListRepository.getAllWatchList(uid)
    } ?: flowOf(emptyList()))
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleAddWatchList(anime: TopAnime, isInWatchList: Boolean) {
        val uid = auth.currentUser?.uid ?: return
        viewModelScope.launch {
            if (isInWatchList) {
                watchListRepository.removeFromWatchList(anime.id, uid) // Oper uid
            } else {
                watchListRepository.addToWatchList(anime.toWatchList(uid)) // Gunakan mapper + uid
            }
        }
    }

    fun checkIsInWatchList(id: Int): Flow<Boolean> {
        val uid = auth.currentUser?.uid
        return if (uid != null) watchListRepository.isInWatchList(id, uid) else flowOf(false) //
    }
}