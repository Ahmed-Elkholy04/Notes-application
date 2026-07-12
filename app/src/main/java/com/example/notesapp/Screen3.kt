package com.example.notesapp

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun NoteDetails(navController: NavHostController,

                note: Notestr.Note,

                onDelete: (Notestr.Note) -> Unit) {

    val activity = LocalActivity.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 10.dp,top=40.dp)
    ) {


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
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



        }

        Spacer(modifier = Modifier.height(32.dp))


        Text(
            text = note.title,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))


        Text(
            text = "Description",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))


        Text(
            text = note.description,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Created",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))


        Text(
            text = note.date,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.weight(1f))


        OutlinedButton(
            onClick = {
                onDelete(note)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor =  MaterialTheme.colorScheme.error
            )
        ) {

            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete"
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Delete Note",
                fontSize = 18.sp
            )

        }

    }

}