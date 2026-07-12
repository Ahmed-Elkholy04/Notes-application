package com.example.notesapp

import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddNote(   navController: NavHostController,
               onSave: (Notestr.Note) -> Unit){
    val activity = LocalActivity.current

    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth()
            .padding(top = 20.dp),
            verticalAlignment = Alignment.CenterVertically,

        ) {

            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back"
                )
            }

            Text(
                text = "Add Note",
                modifier = Modifier.weight(1f),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

        }

        Spacer(modifier = Modifier.height(50.dp))


        Text(
            text = "Title",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))


        OutlinedTextField(
            value = title,
            onValueChange = {
                title = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Enter title")
            }
        )

        Spacer(modifier = Modifier.height(4.dp))


        Text(
            text = "Title is required",
            color = MaterialTheme.colorScheme.error,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Description",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))


        OutlinedTextField(
            value = description,
            onValueChange = {
                description = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            placeholder = {
                Text("Enter note")
            }
        )

        Spacer(modifier = Modifier.height(340.dp))


        Button(
            onClick = {
                val note = Notestr.Note(
                    title = title,
                    description = description,
                    date = "Today"
                )

                onSave(note)

                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {

            Text(
                text = "Save",
                fontSize = 18.sp
            )

        }

    }
}