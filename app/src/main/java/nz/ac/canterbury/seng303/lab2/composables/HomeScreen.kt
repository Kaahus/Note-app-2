package nz.ac.canterbury.seng303.lab2.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun Home(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome to Note App")
        Button(onClick = { navController.navigate("CreateNote") }) {
            Text("Create Note")
        }
        Button(onClick = { navController.navigate("NoteCard/1") }) {
            Text("Go to Note Card")
        }
        Button(onClick = { navController.navigate("NoteList") }) {
            Text("Note List")
        }
        Button(onClick = { navController.navigate("NoteGrid") }) {
            Text("Note Grid")
        }
    }
}
