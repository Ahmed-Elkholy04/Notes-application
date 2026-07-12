package com.example.notesapp



import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    var selectedNote by remember {

        mutableStateOf<Notestr.Note?>(null)

    }


    val navController = rememberNavController()

    val notes = remember {
        mutableStateListOf<Notestr.Note>()
    }

    NavHost(
        navController = navController,
        startDestination = "notes"
    ) {

        composable("notes") {

            Notes(
                navController = navController,
                notes = notes,
                onNoteClick = { note ->

                    selectedNote = note

                    navController.navigate("details")

                }
            )

        }

        composable("add") {
            AddNote(
                navController = navController,
                onSave = { note ->

                    notes.add(note)

                }
            )
        }

        composable("details") {

            selectedNote?.let {

                NoteDetails(

                    navController = navController,

                    note = it,

                    onDelete = { note ->

                        notes.remove(note)

                        navController.popBackStack()

                    }

                )

            }

        }

    }

}