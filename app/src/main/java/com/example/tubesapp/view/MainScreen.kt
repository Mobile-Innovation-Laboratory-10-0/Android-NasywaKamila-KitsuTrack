package com.example.tubesapp.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.room.Index
import com.example.tubesapp.R

@Composable
fun MainScreen(
    navController: NavController,
    initialIndex: Int = 0
){
    var selectedItem by remember { mutableStateOf(initialIndex) }
    val items = listOf("Home","MyList","Profile")
    val selectedIcons = listOf(R.drawable.homeselected,R.drawable.listselected,R.drawable.profileselected)
    val unselectedIcons = listOf(R.drawable.homeunselected, R.drawable.listunselected, R.drawable.profileunselected)
    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        selected = selectedItem == index,
                        onClick = { selectedItem = index},
                        icon = {
                            Icon(
                                painter = painterResource(
                                    if(selectedItem == index)selectedIcons[index]
                                    else unselectedIcons[index]
                                ),
                                contentDescription = item,
                                tint = Color.Unspecified
                            )
                        },
                        label = {
                            Text(
                                text = item,
                                fontSize = 10.2.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                softWrap = false,
                                modifier = Modifier
                                    .padding(horizontal = 2.dp)
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = Color.Transparent,
                            selectedIconColor = Color.Unspecified,
                            unselectedIconColor = Color.Unspecified
                        )
                    )
                }
            }
        }
    ) { innerPadding->
        val modifierWithPadding = Modifier.padding(innerPadding)
        when(selectedItem){
            0 -> HomepageScreen(navController = navController, modifier = modifierWithPadding)
            1 -> MyListScreen(navController = navController)
            2 -> ProfileScreen(navController = navController)
        }
    }


}