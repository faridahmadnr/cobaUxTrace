package com.example.uxtrace.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uxtrace.R

@Composable
fun ProfileScreen(
    onBack: () -> Unit = {},
    onLogout: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxSize()) {

        // ================= HEADER =================
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(
                    RoundedCornerShape(
                        bottomStart = 24.dp,
                        bottomEnd = 24.dp
                    )
                )
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF0033A1),
                            Color(0xFF001F60)
                        )
                    )
                )
        ) {

            // Logo
            Image(
                painter = painterResource(R.drawable.logo_uxtrace),
                contentDescription = "Logo",
                modifier = Modifier
                    .padding(start = 20.dp)
                    .size(100.dp)
            )

            // Tombol back
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(20.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_back),
                    modifier = Modifier.size(120.dp),
                    contentDescription = "Back",
                    tint = Color.Unspecified,
                )
            }

            // Foto profil
            Image(
                painter = painterResource(R.drawable.avatar_man),
                contentDescription = "Profile Photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.Center)
            )

            // Nama + role
            Column(
                modifier = Modifier.align(Alignment.BottomCenter),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Indra Jaya",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Admin",
                    fontSize = 16.sp,
                    color = Color.White
                )
                Spacer(Modifier.height(16.dp))
            }
        }

        Spacer(Modifier.height(20.dp))

        // ================= DETAIL CARD =================
        ProfileCard("Indra Jaya", R.drawable.ic_user)
        ProfileCard("indra@example.com", R.drawable.ic_email)
        ProfileCard("Admin", R.drawable.ic_role)

        Spacer(modifier = Modifier.weight(1f))

        Divider(
            color = Color(0xFF040404),
            thickness = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 0.dp)
        )

        // ================= LOGOUT =================
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_logout),
                modifier = Modifier.size(45.dp),
                contentDescription = "Logout"
            )
            TextButton(onClick = onLogout) {
                Text("Logout", fontSize = 26.sp, color = Color(0xFF040404))
            }
        }
    }
}

@Composable
fun ProfileCard(text: String, icon: Int) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(30.dp),
                tint = Color.Unspecified
            )
            Spacer(Modifier.width(16.dp))
            Text(text, fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    ProfileScreen()
}