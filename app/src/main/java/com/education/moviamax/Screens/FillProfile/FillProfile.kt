package com.education.moviamax.Screens.FillProfile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.education.moviamax.R
import com.education.moviamax.stateEventControl.FillProfileEvent
import com.education.moviamax.stateEventControl.FillProfileState
import com.education.moviamax.ui.theme.MoviamaxTheme

private val DarkBg = Color(0xFF222222)
private val AccentYellow = Color(0xFFFDE02A)
private val InputBg = Color(0xFF1A1A1A)

@Composable
fun FillProfileScreen(
    state: FillProfileState = FillProfileState(),
    onEvent: (FillProfileEvent) -> Unit = {}
) {
    var genderExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .padding(horizontal = 27.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "‹",
                color = AccentYellow,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .clickable { onEvent(FillProfileEvent.OnBackClicked) }
                    .padding(8.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Fill your profile",
                color = AccentYellow,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Image(
            painter = painterResource(id = R.drawable.profilephoto),
            contentDescription = null,
            modifier = Modifier
                .size(140.dp)
                .clickable { onEvent(FillProfileEvent.OnEditProfilePhotoClicked) }
        )

        Spacer(modifier = Modifier.height(28.dp))

        ProfileInputField(
            value = state.fullName,
            onValueChange = { onEvent(FillProfileEvent.OnFullNameChanged(it)) },
            placeholder = "Full Name"
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileInputField(
            value = state.nickname,
            onValueChange = { onEvent(FillProfileEvent.OnNicknameChanged(it)) },
            placeholder = "Nickname"
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileInputField(
            value = state.email,
            onValueChange = { onEvent(FillProfileEvent.OnEmailChanged(it)) },
            placeholder = "Email",
            keyboardType = KeyboardType.Email,
            trailingContent = {
                Image(
                    painter = painterResource(id = R.drawable.mail),
                    contentDescription = null,
                    modifier = Modifier.padding(end = 16.dp).size(22.dp)
                )
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        ProfileInputField(
            value = state.phoneNumber,
            onValueChange = { onEvent(FillProfileEvent.OnPhoneNumberChanged(it)) },
            placeholder = "Phone Number",
            keyboardType = KeyboardType.Phone,
            leadingContent = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 20.dp, end = 10.dp)
                ) {
                    Text("🇦🇿", fontSize = 20.sp)
                    Spacer(Modifier.width(6.dp))
                    Text("∨", color = AccentYellow, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(10.dp))
                    Box(Modifier.width(1.dp).height(20.dp).background(AccentYellow.copy(alpha = 0.3f)))
                }
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            ProfileInputField(
                value = state.gender,
                onValueChange = {},
                placeholder = "Gender",
                readOnly = true,
                modifier = Modifier.clickable { genderExpanded = !genderExpanded },
                trailingContent = {
                    Text(
                        text = "∨",
                        color = AccentYellow,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .clickable { genderExpanded = !genderExpanded }
                    )
                }
            )

            DropdownMenu(
                expanded = genderExpanded,
                onDismissRequest = { genderExpanded = false },
                modifier = Modifier.fillMaxWidth(0.85f).background(Color(0xFF2A2A2A))
            ) {
                listOf("Male", "Female").forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option, color = AccentYellow, fontWeight = FontWeight.Bold) },
                        onClick = {
                            onEvent(FillProfileEvent.OnGenderChanged(option))
                            genderExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 36.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ActionButton("Skip", Color(0xFF444444), Color.White, Modifier.weight(1f)) {
                onEvent(FillProfileEvent.OnSkipClicked)
            }
            ActionButton("Continue", AccentYellow, Color.Black, Modifier.weight(1f)) {
                onEvent(FillProfileEvent.OnContinueClicked)
            }
        }
    }
}

@Composable
private fun ProfileInputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    readOnly: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    leadingContent: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        readOnly = readOnly,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = ImeAction.Next),
        textStyle = TextStyle(color = AccentYellow, fontSize = 15.sp, fontWeight = FontWeight.Bold),
        placeholder = { Text(placeholder, color = AccentYellow, fontSize = 15.sp, fontWeight = FontWeight.Bold) },
        leadingIcon = leadingContent,
        trailingIcon = trailingContent,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = InputBg,
            unfocusedContainerColor = InputBg,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = AccentYellow
        ),
        shape = RoundedCornerShape(50),
        modifier = modifier.fillMaxWidth().height(54.dp)
    )
}

@Composable
private fun ActionButton(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = containerColor, contentColor = contentColor),
        shape = RoundedCornerShape(50),
        modifier = modifier.height(54.dp)
    ) {
        Text(text = text, fontSize = 16.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview(name = "Fill Profile Screen", showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun FillProfileScreenPreview() {
    MoviamaxTheme {
        FillProfileScreen()
    }
}