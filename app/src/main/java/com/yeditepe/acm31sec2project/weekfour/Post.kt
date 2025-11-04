package com.yeditepe.acm31sec2project.weekfour

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardElevation
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.yeditepe.acm31sec2project.R
import com.yeditepe.acm31sec2project.ui.theme.ACM31Sec2ProjectTheme


data class PostData(
    val avatarId: Int,
    val username: String,
    val location: String,
    val image: Int,
    val likes: Int,
    val mentions: Int
)
val myPost = PostData(
avatarId = R.drawable.baseline_person_3_24,
    username = "username",
    location = "location",
    image = R.drawable.example,
    likes = 100,
    mentions = 10
)

@Composable
fun PostScreen(){
    LazyColumn(modifier = Modifier.fillMaxHeight().fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)) {
        items(10){
            PostCard(myPost)
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun MainScreen(content: @Composable () -> Unit){

    Scaffold(
        topBar = { TopAppBar(
            title = { Text(text = "Instagram") }
        ) },
        bottomBar = {
            BottomAppBar(
               modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                IconButton(onClick = {}) {

                    Icon(
                        painter = painterResource(R.drawable.home_outlined),
                        contentDescription = "Home"
                    )

                }
                IconButton(onClick = {}) {


                    Icon(
                        painter = painterResource(R.drawable.search_outlined),
                        contentDescription = "Search"
                    )

                }
                IconButton(onClick = {}) {
                    Icon(
                        painter = painterResource(R.drawable.share_outlined),
                        contentDescription = "Share"
                    )
                }

            }
        }
    ){
        innerPadding->
        Column(modifier = Modifier.padding(innerPadding)) {
                content()
        }
    }
}

@Composable
fun PostCard(postData: PostData){

    Card() {
        Row() {
            Image(
                painter = painterResource(postData.avatarId),
                contentDescription = "",
                modifier = Modifier.size(40.dp)
            )
            Column {
                Text("${postData.username}")
                Text("${postData.location}")

            }
        }
          Image(painter = painterResource(postData.image),
              contentDescription = "",
              modifier = Modifier.size(height = 300.dp, width = 300.dp))
     Row {
         Icon(painter = painterResource(R.drawable.like_icon)
             , contentDescription = "")
         Icon(painter = painterResource(R.drawable.thumb_down_24dp_1f1f1f_fill0_wght400_grad0_opsz24__1_)
             , contentDescription = "")
     }
        Column {
            Text(text = "Likes: ${postData.likes}")
            Text(text= "Mentions: ${postData.mentions}")
        }
    }
}

@Preview(showSystemUi = true,
    device = "id:pixel_8_pro",
    showBackground = true,
    )
@Composable
fun PostScreenPreview(){
    ACM31Sec2ProjectTheme {
        MainScreen(content = { PostScreen() })

    }
}