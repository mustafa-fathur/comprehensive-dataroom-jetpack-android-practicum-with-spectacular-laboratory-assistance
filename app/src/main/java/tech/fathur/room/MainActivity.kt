package tech.fathur.room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import tech.fathur.room.data.local.db.AppDatabase
import tech.fathur.room.data.repository.NoteRepository
import tech.fathur.room.ui.factory.NoteViewModelFactory
import tech.fathur.room.ui.screens.NoteScreen
import tech.fathur.room.ui.theme.RoomTheme
import tech.fathur.room.ui.viewmodel.NoteViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getDatabase(applicationContext)
        val repo = NoteRepository(db.noteDao())
        val factory = NoteViewModelFactory(repo)

        setContent {
            RoomTheme {
                val vm: NoteViewModel = viewModel(factory = factory)
                Surface(modifier = Modifier.fillMaxSize()) {
                    NoteScreen(vm)
                }
            }
        }
    }
}