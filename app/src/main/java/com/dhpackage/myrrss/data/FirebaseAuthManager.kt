package com.dhpackage.myrrss.data

import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.tasks.await

class FirebaseAuthManager {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    suspend fun registrarUsuario(
        email: String,
        password: String
    ): Result<String> {
        return try {

            val resultado = auth
                .createUserWithEmailAndPassword(
                    email.trim(),
                    password
                )
                .await()

            val uid = resultado.user?.uid

            if (uid != null) {
                Result.success(uid)
            } else {
                Result.failure(
                    Exception("Firebase no devolvió un ID de usuario")
                )
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun iniciarSesion(
        email: String,
        password: String
    ): Result<String> {
        return try {

            val resultado = auth
                .signInWithEmailAndPassword(
                    email.trim(),
                    password
                )
                .await()

            val uid = resultado.user?.uid

            if (uid != null) {
                Result.success(uid)
            } else {
                Result.failure(
                    Exception("Firebase no devolvió un ID de usuario")
                )
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun cerrarSesion() {
        auth.signOut()
    }

    fun usuarioActualUid(): String? {
        return auth.currentUser?.uid
    }

    fun haySesionFirebase(): Boolean {
        return auth.currentUser != null
    }
}