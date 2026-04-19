package com.tatarinov.features.googleAuth

import kotlinx.serialization.Serializable

@Serializable
data class GoogleAuthReceive(
    val idToken: String
)

@Serializable
data class GoogleAuthResponse(
    val token: String?,
    val isAlreadyRegistered: Boolean
)