package com.yeditepe.acm31sec2project.week8.ui

import android.R.attr.type
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationItemColors
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.yeditepe.acm31sec2project.ui.theme.ACM31Sec2ProjectTheme


@Composable
fun FirstView(onClickOne:(String)->Unit,
              onClickTwo:()->Unit){
    var text by rememberSaveable{ mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        TextField(value = text, onValueChange = {text=it})
        Button(onClick = {onClickOne(text)} ) {
            Text(text = "OptionOne")
        }
        Button(onClick = onClickTwo) {
            Text(text = "OptionTwo")
        }
    }
}

@Composable
fun SecondView(onClickBack:()->Unit,
data:String){
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text(text="Second Destination",
            style = MaterialTheme.typography.headlineLarge)
        Text(text = data,
            style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onClickBack) {
            Text(text = "Back")
        }
    }
}

@Composable
fun ThirdView(onClickBack:()->Unit){
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text(text="Third Destination",
            style = MaterialTheme.typography.headlineLarge)
        Button(onClick = onClickBack) {
            Text(text = "Back")
        }
    }
}

@Composable
fun MainScreen(controller: NavHostController){
    Column(modifier = Modifier.fillMaxSize()) {

        NavHost(navController = controller, startDestination = "FirstView") {
            composable("FirstView") {
                FirstView(
                    onClickOne = { str:String->
                        controller.navigate("SecondView/{$str}") },
                    onClickTwo = { controller.navigate("ThirdView") })
            }
            // SECOND VIEW - expects argument
            composable(
                route = "SecondView/{textInFirstView}",
                arguments = listOf(
                    navArgument("textInFirstView") {
                        type = NavType.StringType
                    }
                )
            ) { navBackStackEntry ->

                val text =
                    navBackStackEntry.arguments?.getString("textInFirstView") ?: ""

                SecondView(
                    onClickBack = { controller.navigate("FirstView") },
                    data = text
                )
            }

            composable("ThirdView") {
                ThirdView(onClickBack = { controller.navigate("FirstView") })
            }
        }

    }
}
@Preview(showBackground = false, showSystemUi = true)
@Composable
fun MainScreenPreview(){

    ACM31Sec2ProjectTheme {
        MainScreen(controller = rememberNavController())

    }
}