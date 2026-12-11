package com.education.moviamax.Screens.FillProfile

import androidx.lifecycle.ViewModel
import com.education.moviamax.stateEventControl.FillProfileEvent
import com.education.moviamax.stateEventControl.FillProfileState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FillProfileViewModel : ViewModel() {
    private val _state = MutableStateFlow(FillProfileState())
    val state = _state.asStateFlow()

    fun onEvent(event: FillProfileEvent) {
        when (event) {
            is FillProfileEvent.OnFullNameChanged -> _state.update { it.copy(fullName = event.name) }
            is FillProfileEvent.OnNicknameChanged -> _state.update { it.copy(nickname = event.nickname) }
            is FillProfileEvent.OnEmailChanged -> _state.update { it.copy(email = event.email) }
            is FillProfileEvent.OnPhoneNumberChanged -> _state.update { it.copy(phoneNumber = event.phone) }
            is FillProfileEvent.OnGenderChanged -> _state.update { it.copy(gender = event.gender) }
            else -> {}
        }
    }
}
