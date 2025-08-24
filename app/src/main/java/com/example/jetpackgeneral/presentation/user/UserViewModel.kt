package com.example.jetpackgeneral.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jetpackgeneral.domain.model.User
import com.example.jetpackgeneral.domain.usecase.GetUsersUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<List<User>>(emptyList())
    val state: StateFlow<List<User>> = _state

    init {
        fetchUsers()
    }

    private fun fetchUsers() {
        viewModelScope.launch {
            val users = getUsersUseCase()
            _state.value = users
        }
    }
}