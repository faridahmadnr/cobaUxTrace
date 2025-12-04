package com.example.uxtrace

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import com.example.uxtrace.detail.PageData
import com.example.uxtrace.ui.theme.Blue1

@Composable
fun PageRow(page : PageData) {
    Row(
        modifier = Modifier
            .width(1000.dp) // Increased width for more columns
            .background(Color.White)
            .border(
                width = 1.dp,
                color = Color.Black
            )
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = page.name,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = page.quantity,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )
        Text(
            text = page.min,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )
        Text(
            text = page.max,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )
        Text(
            text = page.avg,
            fontSize = 14.sp,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.Center
        )
//        Text(
//            text = page.date,
//            fontSize = 14.sp,
//            modifier = Modifier.weight(1.5f),
//            textAlign = TextAlign.Center
//        )
    }
}

@Composable
fun HorizontalTable() {
    val pages = listOf(
        PageData("Home", "120", "1", "15", "6", "2025-09-22"),
        PageData("Login", "95", "2", "10", "5", "2025-09-22"),
        PageData("Register", "60", "1", "9", "4", "2025-09-22"),
        PageData("Dashboard", "200", "5", "8", "10", "2025-09-22"),
        PageData("Pengajuan", "80", "1", "12", "5", "2025-09-22"),
        PageData("Akun", "70", "1", "8", "4", "2025-09-22"),
        PageData("Reset Password", "30", "1", "5", "2", "2025-09-22")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.Black, RoundedCornerShape(0.dp))
            .horizontalScroll(rememberScrollState()),
    ) {
        // Column Headers
        item {
            Row(
                modifier = Modifier
                    .width(1000.dp)
                    .background(Color.White)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Page Name",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "Quantity",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Minimum",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Maximum",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Average",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Date",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1.5f),
                    textAlign = TextAlign.Center
                )

            }
        }
        items(pages.size) { page ->
            PageRow(pages[page])
        }
    }
}


@Composable
fun DetailsScreen(
    paddingValues: PaddingValues,
    onBack: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    ) {
        // Header Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Logo - Replace R.drawable.logo with your actual logo resource
            Image(
                painter = painterResource(id = R.drawable.logo_uxtrace), // Replace with your logo
                contentDescription = "UXTrace Logo",
                modifier = Modifier
                    .height(50.dp)
                    .width(120.dp),
                contentScale = ContentScale.Fit
            )

            // User Profile
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Text(
                        text = "Kur Jogja",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                    Text(
                        text = "Admin",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF5B9BD5)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "IJ",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }

//        HorizontalDivider(color = Color.LightGray, thickness = 1.dp)

        // Action Buttons Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                OutlinedButton(
                    onClick = {},
                    modifier = Modifier.height(40.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.Black
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black)
                ) {
                    Icon(
                        Icons.Default.DateRange,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Select date", fontSize = 14.sp)
                }
            }

            OutlinedButton(
                onClick = {},
                modifier = Modifier.height(40.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Black
                ),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.Black)
            ) {
                Text("Download", fontSize = 14.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    painterResource(R.drawable.download_vector),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ){
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = Blue1)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Enter Page",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            HorizontalTable()
        }

    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    MaterialTheme {
        DetailsScreen(paddingValues = PaddingValues())
    }
}

//@Preview(showBackground = true)
//@Composable
//fun PageRowPreview() {
//    MaterialTheme {
//        PageRow("Home", "120", "1", "15", "6", "2025-09-22")
//    }
//}