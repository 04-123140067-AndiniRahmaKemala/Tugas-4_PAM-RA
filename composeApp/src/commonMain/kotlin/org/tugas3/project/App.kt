package org.tugas3.project

import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.resources.painterResource
import org.tugas3.project.data.ProfileUiState
import org.tugas3.project.ui.InfoItem
import org.tugas3.project.ui.ProfileCard
import org.tugas3.project.ui.ProfileHeader
import org.tugas3.project.viewmodel.ProfileViewModel
import tugasindividu3.composeapp.generated.resources.Res
import tugasindividu3.composeapp.generated.resources.my_photo

@Composable
fun App(viewModel: ProfileViewModel = viewModel { ProfileViewModel() }) {
    val uiState by viewModel.uiState.collectAsState()
    var isEditing by remember { mutableStateOf(false) }

    val darkTheme = uiState.isDarkMode || isSystemInDarkTheme()

    val cuteLightTheme = lightColorScheme(
        primary = Color(0xFFE91E63),
        secondary = Color(0xFF9C27B0),
        tertiary = Color(0xFFFFB74D),
        background = Color(0xFFFFF0F5),
        surface = Color.White,
        onPrimary = Color.White,
        primaryContainer = Color(0xFFFFD1DC)
    )

    val cuteDarkTheme = darkColorScheme(
        primary = Color(0xFFFF80AB),
        secondary = Color(0xFFCE93D8),
        background = Color(0xFF1A1A1A)
    )

    MaterialTheme(
        colorScheme = if (darkTheme) cuteDarkTheme else cuteLightTheme,
        typography = Typography()
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            if (isEditing) {
                EditProfileScreen(
                    uiState = uiState,
                    onSave = { name, bio, photoDeleted ->
                        viewModel.updateName(name)
                        viewModel.updateBio(bio)
                        if (photoDeleted) {
                            viewModel.updateProfileImage("deleted")
                        }
                        isEditing = false
                    },
                    onCancel = { isEditing = false },
                    onDarkModeToggle = { viewModel.toggleDarkMode(it) }
                )
            } else {
                ProfileScreen(
                    uiState = uiState,
                    onEditClick = { isEditing = true }
                )
            }
        }
    }
}

@Composable
fun DarkModeToggleCard(
    isDarkMode: Boolean,
    onDarkModeToggle: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Default.Star else Icons.Default.Info, 
                    contentDescription = null,
                    tint = if (isDarkMode) Color(0xFFFFD700) else Color(0xFFFFA500),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "Dark Mode",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isDarkMode) "Tema gelap aktif" else "Tema terang aktif",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
            Switch(
                checked = isDarkMode,
                onCheckedChange = onDarkModeToggle,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = MaterialTheme.colorScheme.primary,
                    checkedTrackColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}

@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onEditClick: () -> Unit
) {
    val profilePainter = if (uiState.profileImageUri == "deleted") {
        null
    } else {
        painterResource(Res.drawable.my_photo)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        
        ProfileHeader(
            name = uiState.name,
            bio = uiState.bio,
            imagePainter = profilePainter,
            skills = uiState.skills // Pass skills to header
        )

        ProfileCard {
            InfoItem(
                icon = Icons.Default.Email,
                label = "Email Address",
                value = uiState.email
            )
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
            InfoItem(
                icon = Icons.Default.Phone,
                label = "Phone Number",
                value = uiState.phone
            )
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f))
            InfoItem(
                icon = Icons.Default.LocationOn,
                label = "Current Location",
                value = uiState.location
            )
        }

        Button(
            onClick = onEditClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Edit My Profile", fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun EditProfileScreen(
    uiState: ProfileUiState,
    onSave: (String, String, Boolean) -> Unit,
    onCancel: () -> Unit,
    onDarkModeToggle: (Boolean) -> Unit
) {
    var name by remember { mutableStateOf(uiState.name) }
    var bio by remember { mutableStateOf(uiState.bio) }
    var photoDeleted by remember { mutableStateOf(uiState.profileImageUri == "deleted") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DarkModeToggleCard(
            isDarkMode = uiState.isDarkMode,
            onDarkModeToggle = onDarkModeToggle,
            modifier = Modifier.padding(top = 16.dp)
        )

        Text(
            "Update Profile 🌸",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        Box(contentAlignment = Alignment.BottomEnd, modifier = Modifier.padding(bottom = 32.dp)) {
            val painter = if (photoDeleted) null else painterResource(Res.drawable.my_photo)
            ProfileHeader(name = "", bio = "", imagePainter = painter)
            
            Row(
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 40.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SmallFloatingActionButton(
                    onClick = { photoDeleted = false },
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset Photo")
                }
                SmallFloatingActionButton(
                    onClick = { photoDeleted = true },
                    containerColor = MaterialTheme.colorScheme.errorContainer
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete Photo", tint = MaterialTheme.colorScheme.error)
                }
            }
        }

        Column(modifier = Modifier.padding(horizontal = 24.dp)) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nickname") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )

            OutlinedTextField(
                value = bio,
                onValueChange = { bio = it },
                label = { Text("Bio Details") },
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
                minLines = 3
            )

            Button(
                onClick = { onSave(name, bio, photoDeleted) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("Save Changes ✨", fontWeight = FontWeight.Bold)
            }

            TextButton(
                onClick = onCancel,
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
            ) {
                Text("Go Back", color = Color.Gray, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
            }
        }
    }
}
