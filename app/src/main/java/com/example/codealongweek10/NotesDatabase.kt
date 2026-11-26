package com.example.codealongweek10

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

//ROOM DATABASE CLASS
//tells room which tables belong to the db
@Database(
    entities = [Note::class],
    version = 1, //1 means first db
    exportSchema = false
)
abstract class NotesDatabase : RoomDatabase() {

    abstract fun noteDao(): NoteDao

//new db instance
    companion object{
        //we want to reuse a simple db instance throughout this app
        //we want a single db through the app
        @Volatile
        private var INSTANCE: NotesDatabase? = null

    //function to return db . if one already exists, use that
    fun getDatabase(context: Context): NotesDatabase{
        return INSTANCE ?: synchronized(this){
            val instance = Room.databaseBuilder(
                //app context
                context.applicationContext,
                //db class
                NotesDatabase::class.java,
                //db name
                "notes_database"
            ).build()
            INSTANCE = instance
            instance
        }
    }
    }
}