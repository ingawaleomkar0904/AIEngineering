package com.ai.aichatapplication.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ai.aichatapplication.ui.theme.ChatPurplePrimary
import com.ai.aichatapplication.ui.theme.ChatTextSecondary

/**
 * Bottom navigation item model.
 */
data class NavigationItem(
    val label: String,
    val icon: ImageVector,
    val isSelected: Boolean = false
)

/**
 * Bottom Navigation Bar component matching Screen 1 in the design screenshot.
 *
 * @param selectedIndex Index of the currently active navigation item.
 * @param modifier Modifier for root container.
 * @param onItemSelected Callback when a navigation item is selected.
 */
@Composable
fun BottomNavBar(
    selectedIndex: Int = 3, // Settings selected by default in screenshot 1
    modifier: Modifier = Modifier,
    onItemSelected: (Int) -> Unit = {}
) {
    val items = listOf(
        NavigationItem("Home", Icons.Outlined.Home),
        NavigationItem("Transfer", Icons.Outlined.SwapHoriz),
        NavigationItem("My Card", Icons.Outlined.CreditCard),
        NavigationItem("Settings", Icons.Outlined.Settings),
        NavigationItem("Profile", Icons.Outlined.Person)
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        color = Color.Transparent,
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                val isSelected = index == selectedIndex
                val contentColor = if (isSelected) ChatPurplePrimary else ChatTextSecondary

                IconButton(
                    onClick = { onItemSelected(index) },
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            tint = contentColor,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = item.label,
                            fontSize = 11.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            color = contentColor,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            }
        }
    }
}
