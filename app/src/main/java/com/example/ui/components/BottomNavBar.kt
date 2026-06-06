package com.example.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class NavItem(val title: String, val route: String, val icon: ImageVector)

val navItems = listOf(
    NavItem("Home", "home", Icons.Default.Home),
    NavItem("Courses", "learn", Icons.Default.MenuBook),
    NavItem("Tutor", "ai_tutor", Icons.Default.SmartToy),
    NavItem("Profile", "profile", Icons.Default.Person)
)

@Composable
fun BottomNavBar(currentRoute: String?, onNavigate: (String) -> Unit) {
    NavigationBar(
        containerColor = Color(0xFFF3EDF7)
    ) {
        navItems.forEach { item ->
            NavigationBarItem(
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        onNavigate(item.route)
                    }
                },
                icon = {
                    Icon(imageVector = item.icon, contentDescription = item.title)
                },
                label = { Text(item.title) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xFFEADDFF),
                    selectedIconColor = Color(0xFF21005D),
                    selectedTextColor = Color(0xFF21005D),
                    unselectedIconColor = Color(0xFF1D1B20).copy(alpha = 0.4f),
                    unselectedTextColor = Color(0xFF1D1B20).copy(alpha = 0.4f)
                )
            )
        }
    }
}
