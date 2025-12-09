package com.yeditepe.acm31sec2project.week10.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.TableInfo
import com.yeditepe.acm31sec2project.week10.database.WordEntity
import com.yeditepe.acm31sec2project.week10.viewmodel.UIState
import com.yeditepe.acm31sec2project.week10.viewmodel.WordViewModel
import com.yeditepe.acm31sec2project.week10.viewmodel.WordViewModelFactory


@Composable
fun MainScreen(wordViewModel: WordViewModel) {
    val words by  wordViewModel.words.collectAsState()
    val uiState by wordViewModel.uiState.collectAsState()

    when(uiState){
        UIState.LOADING -> LoadingScreen()
        UIState.SUCCESS -> SuccessScreen(words)
        else-> ErrorScreen()
    }
}

@Composable
fun ErrorScreen() {
    //TODO("Not yet implemented")
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Text("Error.....")
    }
}

@Composable
fun SuccessScreen(x0: List<WordEntity>) {
    //TODO("Not yet implemented")
    LazyColumn(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
       items(x0){
        it->Card(
            modifier = Modifier.fillMaxSize()
                .padding(20.dp)
                .background(color = MaterialTheme.colorScheme.secondaryContainer,
                   shape = MaterialTheme.shapes.medium)
        ) {
            Text(text = it.word)
        }

    }
}
}

@Composable
fun LoadingScreen() {
    //TODO("Not yet implemented")
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text("Error.....")
    }
}
@Preview
@Composable
fun MainScreenPreview(){
    val model: WordViewModel = viewModel(
        factory = WordViewModelFactory(LocalContext.current)
    )
    MainScreen(model)

}