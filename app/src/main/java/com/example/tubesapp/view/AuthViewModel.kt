package com.example.tubesapp.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tubesapp.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository,
                    private val auth: FirebaseAuth,
                    private val firestore: FirebaseFirestore
) : ViewModel() {

    init{
        fetchUserData()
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
    fun registerUser(name: String, email: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                repository.register(name, email, pass)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Registrasi Gagal")
            }
        }
    }

    fun loginUser(email: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch {
            try {
                repository.login(email, pass)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Login Gagal")
            }
        }

    }

    private val _logoutEvent = MutableSharedFlow<Unit>()
    val logoutEvent = _logoutEvent.asSharedFlow()

    fun logout(){
        repository.logout()
        viewModelScope.launch {
            _logoutEvent.emit(Unit)
        }
    }

    fun updateUserName(newName: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        val uid = auth.currentUser?.uid
        if (uid != null) {
            viewModelScope.launch {
                try {
                    firestore.collection("users").document(uid)
                        .update("name", newName)
                        .addOnSuccessListener {
                            _userName.value = newName
                            onSuccess()
                        }
                        .addOnFailureListener { e ->
                            onError(e.message ?: "Gagal memperbarui nama")
                        }
                } catch (e: Exception) {
                    onError(e.message ?: "")
                }
            }
        } else {
            onError("User tidak ditemukan")
        }
    }

}