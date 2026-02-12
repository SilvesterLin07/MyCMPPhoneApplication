package com.example.museum.viewmodel

import com.example.common.base.BaseEffect
import com.example.common.base.BaseIntent
import com.example.common.base.BaseReducer
import com.example.common.base.BaseResult
import com.example.common.base.BaseState
import com.example.museum.data.model.MuseumObject

data class MuseumDetailState(val loading: Boolean = false, val detail: MuseumObject? = null): BaseState

interface MuseumDetailEffect: BaseEffect

sealed interface MuseumDetailIntent: BaseIntent {
    data class LoadData(val objectId: Int): MuseumDetailIntent
}

sealed interface MuseumDetailResult: BaseResult {
     data object Loading: MuseumDetailResult
     data class Loaded(val detail: MuseumObject): MuseumDetailResult
}

object MuseumDetailReducer: BaseReducer {
    fun reduce(oldState: MuseumDetailState, result: MuseumDetailResult): MuseumDetailState {
        return when (result) {
            is MuseumDetailResult.Loading -> {
                oldState.copy(loading = true)
            }

            is MuseumDetailResult.Loaded -> {
                oldState.copy(loading = false, detail = result.detail)
            }
        }
    }
}