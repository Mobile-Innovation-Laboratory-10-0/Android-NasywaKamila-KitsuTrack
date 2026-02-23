package com.example.tubesapp.repository

import com.example.tubesapp.entity.UserEntity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AuthRepository(
    private val auth : FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    suspend fun login(email : String, password : String){
        auth.signInWithEmailAndPassword(email,password).await()
    }

    fun logout(){
        auth.signOut()
    }

    suspend fun register(name: String, email: String, pass: String) {

        val result = auth.createUserWithEmailAndPassword(email, pass).await()
        val uid = result.user?.uid

        if (uid != null) {
            val userEntity = UserEntity(uid = uid, name = name, email = email)
            //kirim ke cloud
            firestore.collection("users").document(uid).set(userEntity).await()
        }
    }

    fun getCurrentUserEmail(): String?{
        return auth.currentUser?.email
    }

}