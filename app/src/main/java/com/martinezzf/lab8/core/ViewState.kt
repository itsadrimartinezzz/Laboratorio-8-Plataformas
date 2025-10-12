package com.martinezzf.lab8.core


data class ViewState<T>(
    val isLoading: Boolean = false,
    val data: T? = null,
    val hasError: Boolean = false
)
