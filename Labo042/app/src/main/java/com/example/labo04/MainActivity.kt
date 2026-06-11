package com.example.labo04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.Labo04.navigation.AppNavigation
import com.example.labo04.data.local.AppDatabase
import com.example.labo04.ViewModel.GeneralViewModel
import com.example.labo04.ui.theme.Labo04Theme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "tasks-database"
        ).build()

        val taskDao = db.taskDao()

        enableEdgeToEdge()
        setContent {
            Labo04Theme {
                val factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return GeneralViewModel(taskDao) as T
                    }
                }
                val viewModel: GeneralViewModel = viewModel(factory = factory)

                AppNavigation(viewModel)
            }
        }
    }
}
