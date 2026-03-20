package org.tugas3.project.data

data class ProfileUiState(
    val name: String = "Andinirhm",
    val bio: String = "Passionate tech enthusiast and creative soul. Dreaming in code and living in colors. ✨",
    val email: String = "andinirahmak@gmail.com",
    val phone: String = "0895620419449",
    val location: String = "Lampung, Indonesia",
    val isDarkMode: Boolean = false,
    val profileImageUri: String? = "deleted",
    val skills: List<String> = listOf("Kotlin", "Jetpack Compose", "UI Design", "Photography", "Music")
)
