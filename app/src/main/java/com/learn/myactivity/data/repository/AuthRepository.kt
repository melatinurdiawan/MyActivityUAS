package com.learn.myactivity.data.repository

import android.app.Activity
import com.learn.myactivity.data.auth.GoogleAuthUiClient
import com.learn.myactivity.data.auth.SignInResult

class AuthRepository(
    private val googleAuthUiClient: GoogleAuthUiClient
) {
    suspend fun signInWithGoogle(activity: Activity): SignInResult {
        return googleAuthUiClient.signIn(activity)
    }

    suspend fun signOut() {
        googleAuthUiClient.signOut()
    }
}