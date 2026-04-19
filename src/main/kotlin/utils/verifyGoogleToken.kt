package com.tatarinov.utils

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier
import com.google.api.client.http.javanet.NetHttpTransport
import com.google.api.client.json.gson.GsonFactory

fun verifyGoogleToken(idToken: String): GoogleIdToken.Payload? {
    val verifier = GoogleIdTokenVerifier.Builder(
        NetHttpTransport(),
        GsonFactory.getDefaultInstance()
    )
        .setAudience(listOf(System.getenv("GOOGLE_CLIENT_ID") ?: throw IllegalArgumentException("GOOGLE_CLIENT_ID not set")))
        .build()

    return verifier.verify(idToken)?.payload
}