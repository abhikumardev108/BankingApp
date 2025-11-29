package com.example.bankingappui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.bankingappui.data.BottomNavigation
import com.example.bankingappui.data.FirstBottom
import kotlinx.coroutines.selects.select


val itemsList = listOf(
    FirstBottom (
        title = "Home",
        icon = Icons.Default.Home
    ),
    FirstBottom (
        title = "Search",
        icon = Icons.Default.Search
    ),
    FirstBottom (
        title = "Notifications",
        icon = Icons.Default.Notifications
    ),
    FirstBottom (
        title = "Account",
        icon = Icons.Default.AccountCircle
    ),
)




@Composable
@Preview
fun FirstBottomNavigation() {

    var selectedItemIndex by remember { mutableIntStateOf(0) }


    NavigationBar {       // this is for BottomNavigation.
            itemsList.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected = index == selectedItemIndex,
                    onClick = {
                        selectedItemIndex = index
                    },
                    icon = {
                        Icon(imageVector = item.icon, contentDescription = null)
                    },
                    label = {
                        Text(text = item.title)
                    }
                )
            }
    }
}
