package com.example.ahead.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ahead.model.DrawerItem
import com.example.ahead.model.NavigationResponse
import com.example.ahead.repository.NavigationRepository
import kotlinx.coroutines.launch

class NavigationViewModel : ViewModel() {
    private val repository = NavigationRepository()

    private val _navigationData = MutableLiveData<NavigationResponse>()
    val navigationData: LiveData<NavigationResponse> = _navigationData

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchNavigation(authToken: String) {
        viewModelScope.launch {
            try {
                _loading.value = true
                val response = repository.getNavigation(authToken)
                _navigationData.value = response
                _loading.value = false
            } catch (e: Exception) {
                _error.value = e.message
                _loading.value = false
            }
        }
    }

}