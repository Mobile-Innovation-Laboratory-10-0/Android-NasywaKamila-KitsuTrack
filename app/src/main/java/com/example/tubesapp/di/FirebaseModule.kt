package com.example.tubesapp.di

import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import org.koin.dsl.module
import org.koin.dsl.single

val FirebaseModule = module{
    single<FirebaseAuth>{ Firebase.auth }
    single<FirebaseFirestore>{Firebase.firestore}
}