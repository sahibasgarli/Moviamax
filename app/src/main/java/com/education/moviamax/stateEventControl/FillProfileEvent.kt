package com.education.moviamax.stateEventControl

sealed interface FillProfileEvent {
    data class OnFullNameChanged(val name: String) : FillProfileEvent
    data class OnNicknameChanged(val nickname: String) : FillProfileEvent
    data class OnEmailChanged(val email: String) : FillProfileEvent
    data class OnPhoneNumberChanged(val phone: String) : FillProfileEvent
    data class OnGenderChanged(val gender: String) : FillProfileEvent
    object OnEditProfilePhotoClicked : FillProfileEvent
    object OnSkipClicked : FillProfileEvent
    object OnContinueClicked : FillProfileEvent
    object OnBackClicked : FillProfileEvent
}
