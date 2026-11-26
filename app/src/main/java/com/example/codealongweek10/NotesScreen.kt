package com.example.codealongweek10

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.unit.dp


/*
    NOTES SCREEN. this is the view part of our MVVM
 */

@Composable
fun NotesScreen(
    //list of notes from the VM (viewmodel(
    notes: List<Note>,

    //a callback that recieves a string
    onSaveNote: (String) -> Unit
) {
    //text field state. use rememberSaveable
    var noteText by rememberSaveable() {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        //display the screen title
        Text(
            text = "Notes",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        //show the text fields and save button
        Row {
            OutlinedTextField(
                value = noteText,
                onValueChange = {
                    noteText = it
                },
                label = {Text("New Note")
                },
                modifier = Modifier.weight(1f),
                singleLine = true
            )

            Spacer(modifier = Modifier.width(8.dp))

            //SAVE BUTTON
            Button(
                onClick = {
                    onSaveNote(noteText)
                    noteText = ""
                },
                enabled = noteText.isNotBlank()
            ) {
                Text("Save")
            }
            Spacer(modifier = Modifier.height(24.dp))

            //save notes heading
            Text(
                text = "Save Notes",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))

            //display saved notes
            LazyColumn(){
                items(
                    items = notes,
                    key = {note -> note.id}
                ){
                    //lambda that will run for each note that needs to be displayed
                    note ->
                    Text(
                        text = note.text,
                        modifier = Modifier.padding(
                            vertical = 10.dp
                        )
                    )
                }
            }
        }
    }
}