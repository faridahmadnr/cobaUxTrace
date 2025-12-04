import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun NavigationDrawer(
    drawerState: DrawerState,
    scope: CoroutineScope,
    onMenuClick: (String) -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier.width(200.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1565C0), Color(0xFF0D47A1))
                    )
                )
                .padding(16.dp)
        ) {
            Text(
                "UXTrace",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Spacer(Modifier.height(24.dp))

            val menus = listOf(
                "Home", "Enter Page", "Stay Page", "Slide Page",
                "Button Show", "Button Click",
                "Confirm Value", "Confirm Result"
            )

            menus.forEach { menu ->
                Text(
                    text = menu,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            scope.launch {
                                drawerState.close()
                                onMenuClick(menu)
                            }
                        }
                        .padding(vertical = 8.dp),
                    fontSize = 14.sp
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                "Logout",
                color = Color.White,
                modifier = Modifier
                    .clickable {
                        scope.launch {
                            drawerState.close()
                        }
                    }
                    .padding(8.dp)
            )
        }
    }
}
