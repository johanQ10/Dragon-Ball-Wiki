package com.jlbit.dragonballwiki.ui.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.jlbit.dragonballwiki.domain.model.Character
import com.jlbit.dragonballwiki.ui.viewmodel.HomeViewModel

@Composable
fun HomeView (
    homeViewModel: HomeViewModel = hiltViewModel(),
    onItemClick: (Character) -> Unit
) {
    val characters = homeViewModel.characters.value

    HomeContent(characters, onItemClick)
}

@Composable
fun HomeViewMockup() {
    val characters = listOf<Character>(
        Character(1, "Johan Test"),
        Character(2, "Oriana Test"),
        Character(3, "Robert Test")
    )

    HomeContent(characters)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    characters: List<Character>,
    onItemClick: ((Character) -> Unit)? = null
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("User List") }) },
        content = { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
            ) {
                characters.forEach { user ->
                    UserCard(user, onItemClick)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    )
}

@Composable
fun UserCard(
    character: Character,
    onItemClick: ((Character) -> Unit)? = null
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { onItemClick?.invoke(character) }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Name: ${character.name}")
            Text(text = "Email: ${character.race}")
        }
    }
}

@Preview
@Composable
fun HomeViewPreview() {
    HomeViewMockup()
}