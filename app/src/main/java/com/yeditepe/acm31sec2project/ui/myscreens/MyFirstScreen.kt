package com.yeditepe.acm31sec2project.ui.myscreens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.yeditepe.acm31sec2project.R
import com.yeditepe.acm31sec2project.ui.theme.ACM31Sec2ProjectTheme

@Composable
fun Profile(){
    Row (modifier= Modifier.fillMaxWidth()
        .padding(top = 25.dp, start = 15.dp)){
        Icon(painter =
            painterResource(id=R.drawable.ic_launcher_foreground),
            contentDescription = "")
        Column {
            Text(text = "Engin Kandıran")
            Text(text = "Instructor")
        }
    }

}

@Preview(showBackground = false, showSystemUi = true)
@Composable
fun ProfilePreview(){
    ACM31Sec2ProjectTheme {
        Profile()
    }
}