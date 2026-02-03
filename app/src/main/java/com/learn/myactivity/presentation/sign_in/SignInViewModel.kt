package com.learn.myactivity.presentation.sign_in

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.learn.myactivity.data.auth.SignInResult
import com.learn.myactivity.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SignInViewModel(
    private val authRepository: AuthRepository) : ViewModel() {

    private val _state = MutableStateFlow(SignInState())
    val state = _state.asStateFlow()

    fun signIn(activity: Activity) {
        viewModelScope.launch {
            val result: SignInResult = authRepository.signInWithGoogle(activity)
            _state.value = if (result.data != null) {
                SignInState(isSignInSuccessful = true)
            } else {
                SignInState(signInError = result.errorMessage)
            }
        }
    }
    fun signOut() {
        viewModelScope.launch {
            authRepository.signOut()
            _state.value = SignInState()
        }
    }

    fun resetState() {
        _state.value = SignInState()
    }
}