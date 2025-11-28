package com.example.linearandconstrainlayouts.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TenantViewModel : ViewModel() {
    private val _firstName = MutableLiveData<String>()
    private val _tenantCount = MutableLiveData<Int>().apply {
        value = 0
    }

    val firstName: LiveData<String>
        get() = _firstName

    val tenantCount: LiveData<Int>
        get() = _tenantCount

    fun setFirstName(name: String) {
        _firstName.value = name
        _tenantCount.value = (_tenantCount.value ?: 0) + 1
    }
}