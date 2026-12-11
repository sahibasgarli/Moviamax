package com.education.moviamax.stateEventControl

data class FillProfileState(
    val fullName: String = "",
    val nickname: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val gender: String = "",
    val isLoading: Boolean = false
)
