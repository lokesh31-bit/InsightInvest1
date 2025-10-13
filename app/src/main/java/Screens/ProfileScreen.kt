@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.insightinvest.ui.screen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage

data class UserProfile(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val location: String = "",
    val investmentGoal: String = "",
    val riskTolerance: String = "",
    val experienceLevel: String = "",
    val profileImageUrl: String = ""
)

@Composable
fun ProfileScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()
    val storage = FirebaseStorage.getInstance()
    val uid = auth.currentUser?.uid ?: ""

    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf(auth.currentUser?.email ?: "") }
    var phone by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var investmentGoal by remember { mutableStateOf("") }
    var riskTolerance by remember { mutableStateOf("") }
    var experienceLevel by remember { mutableStateOf("") }
    var profileImageUrl by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    // Image picker
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        selectedImageUri = uri
    }

    // Fetch existing profile
    LaunchedEffect(uid) {
        if (uid.isNotEmpty()) {
            db.collection("users").document(uid).get()
                .addOnSuccessListener { doc ->
                    doc.toObject(UserProfile::class.java)?.let { profile ->
                        fullName = profile.fullName
                        phone = profile.phone
                        location = profile.location
                        investmentGoal = profile.investmentGoal
                        riskTolerance = profile.riskTolerance
                        experienceLevel = profile.experienceLevel
                        profileImageUrl = profile.profileImageUrl
                    }
                }
        }
    }

    val gradientBackground = Brush.verticalGradient(listOf(Color(0xFF1A73E8), Color(0xFF0F9D58)))

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile", color = Color.White, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1A73E8))
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(gradientBackground)
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Complete Your Profile", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "Help InsightInvest personalize insights for you by completing your profile.",
                color = Color.White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(20.dp))

            // Profile picture
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
                    .clickable { launcher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                val painter = rememberAsyncImagePainter(model = selectedImageUri ?: profileImageUrl)
                Image(
                    painter = painter,
                    contentDescription = "Profile Image",
                    modifier = Modifier.fillMaxSize().clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Tap to select profile image", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
            Spacer(modifier = Modifier.height(20.dp))

            // Input fields
            ProfileInputField(label = "Full Name", value = fullName, onValueChange = { fullName = it })
            ProfileInputField(label = "Email", value = email, onValueChange = {}, enabled = false)
            ProfileInputField(label = "Phone Number", value = phone, onValueChange = { phone = it })
            ProfileInputField(label = "Location", value = location, onValueChange = { location = it })
            ProfileInputField(label = "Investment Goal", value = investmentGoal, onValueChange = { investmentGoal = it })
            ProfileInputField(label = "Risk Tolerance", value = riskTolerance, onValueChange = { riskTolerance = it })
            ProfileInputField(label = "Experience Level", value = experienceLevel, onValueChange = { experienceLevel = it })

            Spacer(modifier = Modifier.height(24.dp))

            // Save button
            Button(
                onClick = {
                    if (selectedImageUri != null) {
                        val ref = storage.reference.child("profile_images/$uid.jpg")
                        ref.putFile(selectedImageUri!!)
                            .addOnSuccessListener {
                                ref.downloadUrl.addOnSuccessListener { uri ->
                                    profileImageUrl = uri.toString()
                                    saveProfile(
                                        db, uid, fullName, email, phone, location,
                                        investmentGoal, riskTolerance, experienceLevel, profileImageUrl
                                    ) { msg -> message = msg }
                                }
                            }
                            .addOnFailureListener { message = "Failed to upload image: ${it.message}" }
                    } else {
                        saveProfile(
                            db, uid, fullName, email, phone, location,
                            investmentGoal, riskTolerance, experienceLevel, profileImageUrl
                        ) { msg -> message = msg }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F9D58))
            ) {
                Text("Save Profile", color = Color.White, fontWeight = FontWeight.Bold)
            }

            if (message.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(message, color = Color.Yellow, fontWeight = FontWeight.Medium)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Logout button
            Button(
                onClick = {
                    auth.signOut()
                    navController.navigate("login") { popUpTo("dashboard") { inclusive = true } }
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
            ) {
                Text("Logout", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProfileInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    enabled: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        enabled = enabled,
        singleLine = true
    )
}

private fun saveProfile(
    db: FirebaseFirestore,
    uid: String,
    fullName: String,
    email: String,
    phone: String,
    location: String,
    investmentGoal: String,
    riskTolerance: String,
    experienceLevel: String,
    profileImageUrl: String,
    onComplete: (String) -> Unit
) {
    val profile = UserProfile(fullName, email, phone, location, investmentGoal, riskTolerance, experienceLevel, profileImageUrl)
    db.collection("users").document(uid).set(profile)
        .addOnSuccessListener { onComplete("Profile saved successfully!") }
        .addOnFailureListener { onComplete("Failed to save profile: ${it.message}") }
}
