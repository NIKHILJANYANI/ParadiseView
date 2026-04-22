package com.paradiseview.hotel.ui.auth

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.paradiseview.hotel.data.local.AppDatabase
import com.paradiseview.hotel.data.model.User
import com.paradiseview.hotel.data.repository.UserRepository
import com.paradiseview.hotel.utils.SharedPreferencesHelper
import com.paradiseview.hotel.utils.ValidationUtils
import kotlinx.coroutines.launch
import java.util.UUID

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserRepository(AppDatabase.getDatabase(application).userDao())

    val loginResult = MutableLiveData<LoginResult>()
    val registerResult = MutableLiveData<RegisterResult>()
    val isLoading = MutableLiveData(false)

    fun login(email: String, password: String) {
        if (!ValidationUtils.isValidEmail(email)) {
            loginResult.value = LoginResult.Error("Please enter a valid email address")
            return
        }
        if (!ValidationUtils.isValidPassword(password)) {
            loginResult.value = LoginResult.Error("Password must be at least 6 characters")
            return
        }
        isLoading.value = true
        viewModelScope.launch {
            val passwordHash = ValidationUtils.hashPassword(password)
            val user = repository.login(email, passwordHash)
            isLoading.postValue(false)
            if (user != null) {
                SharedPreferencesHelper.saveUserSession(
                    getApplication(), user.id, user.name, user.email
                )
                loginResult.postValue(LoginResult.Success(user))
            } else {
                loginResult.postValue(LoginResult.Error("Invalid email or password"))
            }
        }
    }

    fun register(name: String, email: String, phone: String, password: String) {
        when {
            !ValidationUtils.isValidName(name) ->
                registerResult.value = RegisterResult.Error("Please enter your full name")
            !ValidationUtils.isValidEmail(email) ->
                registerResult.value = RegisterResult.Error("Please enter a valid email")
            !ValidationUtils.isValidPhone(phone) ->
                registerResult.value = RegisterResult.Error("Please enter a valid 10-digit phone number")
            !ValidationUtils.isValidPassword(password) ->
                registerResult.value = RegisterResult.Error("Password must be at least 6 characters")
            else -> {
                isLoading.value = true
                viewModelScope.launch {
                    val user = User(
                        id = UUID.randomUUID().toString(),
                        name = name,
                        email = email,
                        phone = phone,
                        passwordHash = ValidationUtils.hashPassword(password)
                    )
                    val success = repository.register(user)
                    isLoading.postValue(false)
                    if (success) {
                        registerResult.postValue(RegisterResult.Success)
                    } else {
                        registerResult.postValue(RegisterResult.Error("An account with this email already exists"))
                    }
                }
            }
        }
    }

    sealed class LoginResult {
        data class Success(val user: User) : LoginResult()
        data class Error(val message: String) : LoginResult()
    }

    sealed class RegisterResult {
        object Success : RegisterResult()
        data class Error(val message: String) : RegisterResult()
    }
}
