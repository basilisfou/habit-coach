package com.vasfourapps.habitcoach.ai.contract

sealed interface AiResult<out T> {
    data class Ok<T>(val value: T) : AiResult<T>
    data class Rejected(val reason: String) : AiResult<Nothing>
    data object Unavailable : AiResult<Nothing>
}
