package com.example.tubesapp.view

import com.example.tubesapp.entity.ReadList
import com.example.tubesapp.entity.TopManga
import com.example.tubesapp.repository.TopMangaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.entity.TopAnime
import com.example.tubesapp.repository.ReadListRepository
import com.example.tubesapp.repository.TopAnimeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.tubesapp.mapper.toReadListEntity
import kotlinx.coroutines.flow.flowOf

class HomepageViewModel(
    private val mangaRepository: TopMangaRepository,
    private val readListRepository: ReadListRepository,
    private val animeRepository: TopAnimeRepository,
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : ViewModel() {
    private val _mangaList = MutableStateFlow<List<TopManga>>(emptyList())
    private val _animeList = MutableStateFlow<List<TopAnime>>(emptyList())
    val mangaList : StateFlow<List<TopManga>> = _mangaList
    val animeList : StateFlow<List<TopAnime>> = _animeList
    init{
        fetchTopManga()
        fetchTopAnime()
        fetchUserData()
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

    fun toggleAddReadList(manga : TopManga, isInReadList: Boolean){
        val uid = auth.currentUser?.uid ?: return

        viewModelScope.launch {
            if(isInReadList){
                readListRepository.removeFromReadList(manga.id, uid)
            } else{
                val readListItem = manga.toReadListEntity(uid)
                readListRepository.addToReadList(readListItem)
            }
        }
    }

    fun checkIsInReadList(id:Int): Flow<Boolean> {
        val uid = auth.currentUser?.uid
        return if (uid != null) {
            readListRepository.isInReadList(id, uid)
        } else {
            flowOf(false)
        }
    }
    private val _userName = MutableStateFlow("Guest")
    val userName: StateFlow<String> = _userName

    fun fetchUserData() {
        val uid = auth.currentUser?.uid
        if (uid != null) {
            firestore.collection("users").document(uid).get()
                .addOnSuccessListener { document ->
                    _userName.value = document.getString("name") ?: "User"
                }
        }
    }
}