package com.example.usercatsapp.presentation.navigation

import kotlinx.serialization.Serializable


@Serializable
object LoginRoute


@Serializable
data class ListRoute(val username: String)