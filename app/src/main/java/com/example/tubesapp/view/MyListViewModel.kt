package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.repository.ReadListRepository
import com.example.tubesapp.repository.TopMangaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MyListViewModel(private val readListRepository: ReadListRepository) : ViewModel() {
    val readList : StateFlow<List<TopManga>> = readListRepository.getAllReadList()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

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