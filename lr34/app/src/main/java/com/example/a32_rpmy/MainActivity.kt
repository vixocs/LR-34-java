@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.a32_rpmy

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.a32_rpmy.ui.theme._32RPMYTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _32RPMYTheme {
                val navController = rememberNavController()
                NavGraph(navController, modifier = Modifier)
            }
        }
    }
}

@Composable
fun MainScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {

    val context = LocalContext.current
    val pagerState = rememberPagerState(initialPage = 0) { 3 }
    var selectedTab by remember { mutableIntStateOf(pagerState.currentPage) }
    val namesPages = listOf<String>("Напитки","Блюда","Заведения" )

    LaunchedEffect(selectedTab) {
        pagerState.scrollToPage(selectedTab)
    }

    LaunchedEffect(pagerState.currentPage) {
        selectedTab = pagerState.currentPage
    }

    Scaffold(
        topBar = {
            Column() {
                TopAppBar(
                    modifier = Modifier,
                    title = {Text(text = "Коффе и закуски")},
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary,
                        actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
                TabRow(
                    selectedTabIndex = selectedTab
                ) {
                    for (index in 0 until pagerState.pageCount) {
                        Tab(
                            selected = index == selectedTab,
                            onClick = {
                                selectedTab = index
                            }) {
                            Text(
                                text = namesPages[index],
                                modifier = Modifier.padding(vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    ) {
        paddingValues ->
        Column (
            modifier = Modifier.padding(paddingValues)
        ){
            HorizontalPager(state = pagerState) {
                    currentPage ->
                when(currentPage){
                    0 -> DrinksScreen(navController, sharedViewModel)
                    1 -> DishScreen(navController,sharedViewModel)
                    2 -> EstablishmentScreen(navController,sharedViewModel)
                    else -> {

                    }
                }
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
@Preview(showBackground = true)
fun MainScreenPreview(){
    MainScreen(navController = rememberNavController(), sharedViewModel = SharedViewModel())
}