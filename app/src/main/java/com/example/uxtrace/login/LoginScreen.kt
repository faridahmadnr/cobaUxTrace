package com.example.uxtrace

import com.example.uxtrace.ui.theme.*


import android.R.drawable
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset.Companion.Unspecified
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
//import androidx.compose.material3.
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip

@Composable
fun LoginScreen(paddingValues: PaddingValues){
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }


    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var rememberMeState by remember { mutableStateOf(false) }

    val loginAssets: Painter = painterResource(id = R.drawable.login_image)



//    val image: Painter = painterResource(id = R.drawable.ic_login_image)


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. COLUMN BAGIAN ATAS (GAMBAR)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.25f)
                .background(Color.White)
        ) {
            Image(
                painter = loginAssets,
                contentDescription = "Gambar ilustrasi login",
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.6f)
//                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF0018BE),
                            Color(0xFF0033A1),
                            Color(0xFF001F60)
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp)) // Dipertahankan untuk jarak dari atas

            Text(
                text = "Login",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = email,
                onValueChange = { email = it },
                label = {
                    Text(
                        emailError.ifEmpty { "Email" },
                        color = if (emailError.isNotEmpty()) Color.Red else Color.Gray
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Rounded.AccountCircle,
                        contentDescription = "",
                        tint = Color.Gray
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp, horizontal = 20.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            TextField(
                value = password,
                onValueChange = { password = it },
                label = {
                    Text(
                        passwordError.ifEmpty { "Password" },
                        color = if (passwordError.isNotEmpty()) Color.Red else Color.Gray
                    )
                },
                leadingIcon = {
                    Icon(
                        Icons.Rounded.Lock,
                        contentDescription = "",
                        tint = Color.Gray
                    )
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    val image = if (passwordVisible)
                        painterResource(id = R.drawable.outline_visibility_24)
                    else painterResource(id = R.drawable.outline_visibility_off_24)

                    Icon(
                        painter = image,
                        contentDescription = "",
                        modifier = Modifier.clickable { passwordVisible = !passwordVisible },
                        tint = Color.Gray
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp, horizontal = 20.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically

            ) {
                Checkbox(
                    checked = rememberMeState,
                    onCheckedChange = { newState ->
                        rememberMeState = newState
                    }

                )
                Text(
                    text = "Remember me",
                    modifier = Modifier
                        .clickable { rememberMeState = !rememberMeState }
                        .padding(start = 4.dp),
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // BUTTON LOGIN
            Button(
                onClick = {
                    emailError = if (email.isBlank()) "Email is required" else ""
                    passwordError = if (password.isBlank()) "Password is required" else ""
                    if (emailError.isEmpty() && passwordError.isEmpty()) {
                        // handle untuk login disini, misal direct ke halaman utama
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp)
                    .height(40.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black
                )
            ) {
                Text(text = "Login", fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(20.dp))


            Spacer(modifier = Modifier.height(10.dp))
        }
    }

//        Row {
//            Text(
//                text = "Don't have an account?",
//                color = Color.Black
//            )
//            Text(
//                text = " Sign up now!",
//                color = Color.Black,
//                modifier = Modifier.clickable {
//                    // handle sign up logic
//                }
//            )
//        }
    }


    // VOL 1 HASIL TUTORIAL YOUTUBE. GOOD ENOUGH ^^


//    Column (modifier = Modifier.fillMaxSize().padding(paddingValues), horizontalAlignment = Alignment.CenterHorizontally){
//        Image(
//            painter = loginAssets,
//            contentDescription = "Gambar ilustrasi login",
//            modifier = Modifier
//                .fillMaxWidth()
//                .size(250.dp) // Sesuaikan ukuran sesuai kebutuhan
//                .align(Alignment.CenterHorizontally),
//            contentScale = ContentScale.Crop // Opsi untuk bagaimana gambar di-scale
//        )
//
//        Spacer(modifier = Modifier.height(32.dp))
//
//
//
//        Text(text = "Login", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        TextField(
//            value = email,
//            onValueChange = {email = it},
//            label = { Text(emailError.ifEmpty { "Email" }, color = if (emailError.isNotEmpty()) Color.Red else Color.Unspecified)},
//            leadingIcon = {
//                Icon(Icons.Rounded.AccountCircle,
//                    contentDescription = "")
//            },
//            shape = RoundedCornerShape(8.dp),
//            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp, horizontal = 20.dp),
//            colors = TextFieldDefaults.colors(
//                focusedContainerColor = Transparent,
//                focusedIndicatorColor = Transparent
//            )
//
//        )
//        Spacer(modifier = Modifier.height(8.dp))
//
//        TextField(
//            value = password,
//            onValueChange = {password = it},
//            label = { Text(passwordError.ifEmpty { "Password" }, color = if (passwordError.isNotEmpty()) Color.Red else Color.Unspecified)},
//            leadingIcon = {
//                Icon(Icons.Rounded.Lock, contentDescription = "")
//            },
//            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation (),
//            trailingIcon = {
//                val image = if (passwordVisible)
//                    painterResource(id = R.drawable.outline_visibility_24)
//                else painterResource(id = R.drawable.outline_visibility_off_24)
//
//                Icon(
//                    painter = image,
//                    contentDescription = "",
//                    modifier = Modifier.clickable { passwordVisible = !passwordVisible}
//                )
//            },
//
//            shape = RoundedCornerShape(8.dp),
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 4.dp, horizontal = 20.dp),
//            colors = TextFieldDefaults.colors(
//                focusedIndicatorColor = Transparent,
//                unfocusedIndicatorColor = Transparent
//            )
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(
//            onClick = {
//                emailError = if (email.isBlank()) "Email is required" else ""
//                passwordError = if (password.isBlank()) "Password is required" else ""
//                if (emailError.isEmpty() && passwordError.isEmpty()) {
//                    //handle untuk login here
//                }
//            },
//            modifier = Modifier.fillMaxWidth().padding(horizontal = 90.dp)
//        ) {
//            Text( text = "Login")
//        }
//
//
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Text(text = "Forgot Password?",
//            color = MaterialTheme.colorScheme.primary,
//            modifier = Modifier.clickable{
//                //handle untuk logic forgot password. kalau nggak ada yaudah tinggal di comment
//            }
//        )
//
//        Spacer(modifier = Modifier.height(50.dp))
//
//        Row {
//            Text(text = "Dont have an account?")
//            Text(text = "Sign in now!",
//                color = MaterialTheme.colorScheme.primary,
//                modifier = Modifier.clickable {
//                    //handle sign up logic!!
//                }
//
//                )
//        }
//    }



@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    LoginScreen(paddingValues = PaddingValues())
}