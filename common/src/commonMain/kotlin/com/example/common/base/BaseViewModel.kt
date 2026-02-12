package com.example.common.base
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class BaseViewModel<S: BaseState, E: BaseEffect, I: BaseIntent, R: BaseResult>(initState: S): ViewModel() {
    private val _state = MutableStateFlow<S>(initState)
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<E>()
    val effect = _effect.asSharedFlow()

    protected val currentState: S get() = _state.value

    fun updateState(result: R) {
        _state.update { oldState ->
            reduce(oldState, result)
        }
    }

    fun emitEffect(effect: E) {
        viewModelScope.launch {
            _effect.emit(effect)
        }
    }

    abstract fun handleIntent(intent: I)

    protected abstract fun reduce(oldState: S, result: R): S
}