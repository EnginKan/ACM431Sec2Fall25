package com.yeditepe.acm31sec2project.week7.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LoginInfo(
    var email: String="",
    var password: String="",
    var gender: String="",
    var birthDate: String=""
)

class LoginInfoViewModel(): ViewModel() {
    //which stateful variable that holds application data
    private var _uiState = MutableStateFlow<LoginInfo>(LoginInfo())

    val uiState = _uiState.asStateFlow()

    fun updateEmail(email: String){
        _uiState.value.email = email
        }
    fun updatePassword(password: String){
        _uiState.value.password = password
        }

    fun updateGender(gender: String){
        _uiState.value.gender = gender
        }

    fun updateBirthDate(birthDate: String){
        _uiState.value.birthDate = birthDate
    }
}