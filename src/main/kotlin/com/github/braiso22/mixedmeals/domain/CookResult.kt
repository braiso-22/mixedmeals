package com.github.braiso22.mixedmeals.domain

sealed interface CookResult {
    data class Success(val wok: Wok) : CookResult
    data object OutputNotEmpty : CookResult
    data object NoDishFound : CookResult
}