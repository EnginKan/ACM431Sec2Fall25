package com.yeditepe.acm31sec2project.week7

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun SimpleTextField(){
    var name by rememberSaveable { mutableStateOf("") }
    Row(
        modifier = Modifier.fillMaxWidth()
            .padding(25.dp)
    ) {
        TextField(value = name,
            onValueChange = {name=it})
    }
}

@androidx.compose.ui.tooling.preview.Preview(showSystemUi = true, showBackground = false)
@Composable
fun SimpleTextFieldPreview(){
    SimpleTextField()
}


