package com.example.museum.viewmodel

import com.example.common.base.BaseEffect
import com.example.common.base.BaseIntent
import com.example.common.base.BaseReducer
import com.example.common.base.BaseResult
import com.example.common.base.BaseState
import com.example.museum.data.model.MuseumObject

data class MuseumListState(
    val loading: Boolean = true,
    val objects: List<MuseumObject> = emptyList(),
    val error:  String? = null) : BaseState

sealed interface MuseumListEffect: BaseEffect {
    data class NavigateToDetail(val objectId: Int): MuseumListEffect
    data class ShowToast(val content: String): MuseumListEffect
}

sealed interface MuseumListIntent: BaseIntent {
    data object Load: MuseumListIntent
    data class Click(val objectId: Int): MuseumListIntent
}

sealed interface MuseumListResult: BaseResult {
    data class Loaded( val objects: List<MuseumObject>): MuseumListResult
    data object Loading: MuseumListResult
    data class Error(val content: String): MuseumListResult
}

object MuseumListReducer: BaseReducer {
    fun reduce(oldState: MuseumListState, result: MuseumListResult): MuseumListState {
        return when (result) {
            is MuseumListResult.Loading -> oldState.copy(loading = true)
            is MuseumListResult.Loaded -> oldState.copy(loading = false, objects = result.objects)
            is MuseumListResult.Error -> oldState.copy(loading = true, error = result.content)
        }
    }
}