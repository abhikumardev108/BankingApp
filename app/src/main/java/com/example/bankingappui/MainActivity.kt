package com.example.bankingappui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.bankingappui.ui.theme.BankingAppUiTheme
import com.google.accompanist.systemuicontroller.rememberSystemUiController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankingAppUiTheme {

                SetBarColor(color = MaterialTheme.colorScheme.background)


                //  A surface container using the 'background' color from the theme.
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }

    @Composable
    private fun SetBarColor(color: Color) {

        val systemUiController = rememberSystemUiController()

        SideEffect {
            systemUiController.setSystemBarsColor(color = color)
        }
    }
}



@Composable
@Preview(showBackground = true)
fun HomeScreen() {

    Scaffold(
        bottomBar = {
            FirstBottomNavigation()
//            BottomNavigationBar()
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding)
        ) {


//            WalletSection()
            MyWalletSectionAlone()
//            Spacer(modifier = Modifier.height(16.dp))
//            CardsSection()
//            Spacer(modifier = Modifier.height(16.dp))
//            FinanceSection()
//            CurrenciesSection()


        }

    }
}