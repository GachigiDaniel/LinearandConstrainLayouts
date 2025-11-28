package com.example.linearandconstrainlayouts.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {
    private val _counter = MutableLiveData<Int>().apply {
        value = 0
    }

    private val _clickCount = MutableLiveData<Int>().apply {
        value = 0
    }

    val counter: LiveData<Int>
        get() = _counter

    val clickCount: LiveData<Int>
        get() = _clickCount

    fun increment() {
        _counter.value = (_counter.value ?: 0) + 1
        _clickCount.value = (_clickCount.value ?: 0) + 1
    }

    fun decrement() {
        _counter.value = (_counter.value ?: 0) - 1
        _clickCount.value = (_clickCount.value ?: 0) + 1
    }

    fun reset() {
        _counter.value = 0
        _clickCount.value = (_clickCount.value ?: 0) + 1
    }
}