package com.example.studysmartplanner.ui.login

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_fieldsAndButtonExist() {
        composeTestRule.setContent {
            LoginScreen(
                uiState = LoginUiState(),
                onEmailChange = {},
                onPasswordChange = {},
                onLogin = {}
            )
        }

        // Fields exist
        composeTestRule.onNodeWithTag("emailField").assertExists()
        composeTestRule.onNodeWithTag("passwordField").assertExists()
        composeTestRule.onNodeWithTag("loginButton").assertExists()
    }

    @Test
    fun loginButton_enabledOnlyWhenFieldsFilled() {
        composeTestRule.setContent {
            var state = LoginUiState()
            LoginScreen(
                uiState = state,
                onEmailChange = { state = state.copy(email = it) },
                onPasswordChange = { state = state.copy(password = it) },
                onLogin = {}
            )
        }

        val email = composeTestRule.onNodeWithTag("emailField")
        val password = composeTestRule.onNodeWithTag("passwordField")
        val button = composeTestRule.onNodeWithTag("loginButton")

        button.assertIsNotEnabled()

        email.performTextInput("test@gmail.com")
        button.assertIsNotEnabled()

        password.performTextInput("123456")
        button.assertIsEnabled()
    }
}
