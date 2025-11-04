package com.yeditepe.acm31sec2project.weekfour

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.yeditepe.acm31sec2project.ui.theme.ACM31Sec2ProjectTheme


@Composable
fun Counter(){
    var counter: MutableState<Int> = rememberSaveable {
        mutableStateOf(0)
    }
    Column(modifier = Modifier.fillMaxWidth()
        .background(color= MaterialTheme.colorScheme.primaryContainer,
            shape = RectangleShape)
        .padding(top= 30.dp)
        .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text(text = "${counter.value}")
        Button(onClick = { counter.value++ }){
            Text(text = "Increment")
                }
    }
}

@Preview(showSystemUi = true)
@Composable
fun CounterPreview(){
    ACM31Sec2ProjectTheme {
        Counter()

    }
}