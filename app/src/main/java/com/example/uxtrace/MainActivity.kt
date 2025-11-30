package com.example.uxtrace

//import MainAppNavigation
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.uxtrace.navigation.AppBar
import com.example.uxtrace.navigation.DrawerBody
import com.example.uxtrace.navigation.DrawerHeader
import com.example.uxtrace.navigation.TestMenuItem
import com.example.uxtrace.ui.theme.UXTraceTheme
import kotlinx.coroutines.launch
import com.example.uxtrace.login.LoginViewModel

//ummbh
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UXTraceTheme {
                MainAppNavigation()


 // IJIN COMMENT DL YAPP.....

//                AppEntryPoint()

//                Scaffold(
//                    modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                )

//                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
//                val scope = rememberCoroutineScope()
//
//                ModalNavigationDrawer(
//                    drawerState = drawerState,
//                    drawerContent = {
//                        DrawerHeader()
//                        DrawerBody(
//                            items = listOf(
//                                TestMenuItem("home", "Home", Icons.Default.Home),
//                                TestMenuItem("settings", "Settings", Icons.Default.Settings),
//                                TestMenuItem("profile", "Profile", Icons.Default.Person),
//                            ),
//                            onItemClick = { item ->
//                                println("Clicked: ${item.title}")
//                                scope.launch { drawerState.close() }
//                            }
//                        )
//                    }
//                ) {
//                    Scaffold(
//                        topBar = {
//                            AppBar {
////                                onNavigationIconClick = {
////                                    drawerState.open()
////                                }
//                            }
//
////                            SmallTopAppBar(
////                                title = { Text("UXTrace") },
////                                navigationIcon = {
////                                    IconButton(onClick = {
////                                        scope.launch { drawerState.open() }
////                                    }) {
////                                        Icon(Icons.Default.Menu, contentDescription = "menu")
////                                    }
////                                }
////                            )
//                        }
//                    ) { inner ->
//                        Text(
//                            "Hello Dashboard!",
//                            modifier = Modifier.padding(inner)
//                        )
//                    }
//                }
//            }
//        }
//    }
//
////
////@Composable
////fun AppEntryPoint() {
////    val navController = rememberNavControlle()
////    val drawerState = rememberDrawerState(DrawerValue.Closed)
////    val scope = rememberCoroutineScope()
////
////    ModalNavigationDrawer(
////        drawerState = drawerState,
////        drawerContent = {
////            DrawerContent(
////                onMenuClick = { route ->
////                    scope.launch { drawerState.close() }
////                    navController.navigate(route) {
////                        launchSingleTop = true
////                    }
////                }
////            )
////        }
////    ) {
////        AppNavHost(navController = navController, drawerState = drawerState)
////    }
////}
//
//    //@Composable
////fun Greeting(name: String, modifier: Modifier = Modifier) {
////    Text(
////        text = "Hello $name!",
////        modifier = modifier
////    )
////}
////
//    @Preview(showBackground = true, widthDp = 360, heightDp = 640)
//    @Composable
//    fun DashboardDrawerPreview() {
//        UXTraceTheme {
//
//            // Drawer always open in Preview
//            val drawerState = rememberDrawerState(initialValue = DrawerValue.Open)
//            val scope = rememberCoroutineScope()
//
//            ModalNavigationDrawer(
//                drawerState = drawerState,
//                drawerContent = {
//                    DrawerHeader()
//                    DrawerBody(
//                        items = listOf(
//                            TestMenuItem("home", "Home", Icons.Default.Home),
//                            TestMenuItem("settings", "Settings", Icons.Default.Settings),
//                            TestMenuItem("profile", "Profile", Icons.Default.Person),
//                        ),
//                        onItemClick = {}
//                    )
//                }
//            ) {
//
//                Scaffold(
//                    topBar = {
//                        AppBar(
//                            onNavigationIconClick = {
//                                // In preview we cannot animate drawer, so do nothing
//                            }
//                        )
//                    }
//                ) { inner ->
//                    Box(
//                        modifier = Modifier
//                            .padding(inner)
//                            .fillMaxSize(),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Text("Dashboard Preview Screen")
//                    }
//                }
            }
        }
    }
}

