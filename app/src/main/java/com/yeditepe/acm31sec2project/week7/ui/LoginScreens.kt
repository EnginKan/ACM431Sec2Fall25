package com.yeditepe.acm31sec2project.week7.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yeditepe.acm31sec2project.ui.theme.ACM31Sec2ProjectTheme
import com.yeditepe.acm31sec2project.week7.viewmodel.LoginInfoViewModel


@Composable
fun LoginScreenOne(model : LoginInfoViewModel){
    val state by model.uiState.collectAsState()
    Column(modifier = Modifier.fillMaxSize()
        .padding(top = 20.dp, bottom = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        TextField(
            value = state.email,
            onValueChange = { model.updateEmail(it) },
            label = { Text("Email") }
        )
        Button(onClick = {}) {
            Text(
                text = "Next"
            )
        }
    }

}

@Composable
fun LoginScreenTwo(model : LoginInfoViewModel){
    val state by model.uiState.collectAsState()
    var confirmedPassword by rememberSaveable { mutableStateOf("") }
    Column(modifier = Modifier.fillMaxSize()
        .padding(top = 20.dp, bottom = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        TextField(
            value = state.password,
            onValueChange = { state.password = it },
            label = { Text("Enter Pasword") }
        )
        TextField(
            value = confirmedPassword,
            onValueChange = { confirmedPassword = it },
            label = { Text("Confirm Password") }
        )
        Button(onClick = {},
            enabled = state.password == confirmedPassword) {
            Text(
                text = "Next"
            )
        }
    }
}

@Preview
@Composable
fun LoginScreenOnePreview(){
    ACM31Sec2ProjectTheme {
        val model: LoginInfoViewModel = viewModel()
        //LoginScreenOne(model = model)
        LoginScreenTwo(model = model)
    }
}