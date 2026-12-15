package com.pulsecatalog.core.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Immutable snapshot rendered by a screen. */
interface UiState

/** User action dispatched from a screen to its ViewModel. */
interface UiIntent

/** One-time side effect (snackbar, navigation) consumed exactly once by the UI. */
interface UiEffect

/**
 * Unidirectional base: intents in, a single [state] stream and a one-shot [effects] stream out.
 * Effects use a [Channel] so they are delivered once even across recomposition.
 */
abstract class MviViewModel<S : UiState, I : UiIntent, E : UiEffect>(initialState: S) : ViewModel() {

    private val mutableState = MutableStateFlow(initialState)
    val state: StateFlow<S> = mutableState.asStateFlow()

    private val effectChannel = Channel<E>(Channel.BUFFERED)
    val effects: Flow<E> = effectChannel.receiveAsFlow()

    protected val currentState: S get() = mutableState.value

    abstract fun onIntent(intent: I)

    protected fun setState(reducer: S.() -> S) = mutableState.update(reducer)

    protected fun sendEffect(effect: E) {
        viewModelScope.launch { effectChannel.send(effect) }
    }
}
