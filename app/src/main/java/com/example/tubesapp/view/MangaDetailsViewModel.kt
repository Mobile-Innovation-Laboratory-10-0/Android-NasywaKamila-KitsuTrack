package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.repository.ReadListRepository
import com.example.tubesapp.repository.TopMangaRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

class MangaDetailsViewModel(
    private val mangaRepository : TopMangaRepository,
    private val readListRepository: ReadListRepository,
    private val auth: FirebaseAuth //
) : ViewModel() {

    private val _manga = MutableStateFlow<TopManga?>(null)
    val manga: StateFlow<TopManga?> = _manga.asStateFlow()

    fun fetchMangaDetails(id: Int) {
        viewModelScope.launch {
            try {
                val result = mangaRepository.getMangaById(id)
                _manga.value = result
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun toggleAddReadList(manga: TopManga, isInReadlist: Boolean) {
        val uid = auth.currentUser?.uid ?: return

        viewModelScope.launch {
            if (isInReadlist) {
                readListRepository.removeFromReadList(manga.id, uid)
            } else {
                val readListItem = ReadList(
                    id = manga.id,
                    tittle = manga.tittle,
                    rank = manga.rank,
                    chapters = manga.chapters,
                    status = manga.status,
                    type = manga.type,
                    synopsis = manga.synopsis,
                    imageUrl = manga.images,
                    score = manga.score,
                    userId = uid //
                )
                readListRepository.addToReadList(readListItem)
            }
        }
    }
    fun checkIsInReadlist(id: Int): Flow<Boolean> {
        val uid = auth.currentUser?.uid
        return if (uid != null) {
            readListRepository.isInReadList(id, uid)
        } else {
            flowOf(false) // Jika user belum login, kembalikan nilai false
        }
    }
}

