package com.yeditepe.acm31sec2project

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yeditepe.acm31sec2project.ui.theme.ACM31Sec2ProjectTheme
import com.yeditepe.acm31sec2project.week10.ui.MainScreen
import com.yeditepe.acm31sec2project.week10.viewmodel.WordViewModel
import com.yeditepe.acm31sec2project.week10.viewmodel.WordViewModelFactory
import com.yeditepe.acm31sec2project.week7.SimpleTextField

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //val intent = Intent(this, SecondActivity::class.java)
        val model: WordViewModel by viewModels{
            WordViewModelFactory(this)
        }


        enableEdgeToEdge()
        setContent {
         ACM31Sec2ProjectTheme {
             MainScreen(model)
         }
        }
    }


    override fun onStart() {
        super.onStart()

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ACM31Sec2ProjectTheme {
        Greeting("Android")
    }
}