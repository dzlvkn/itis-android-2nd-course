package com.example.android2ndcourse.fourth_task.screen

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.android2ndcourse.R
import com.example.android2ndcourse.fourth_task.data.books
import com.example.android2ndcourse.fourth_task.model.SortType
import com.example.android2ndcourse.fourth_task.model.dateToString

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {

    val context = LocalContext.current
    val preferences = context.getSharedPreferences(
        "library_settings",
        Context.MODE_PRIVATE
    )

    var showOnboarding by remember { mutableStateOf(!preferences.getBoolean("onboarding_completed", false)) }
    var showSortSheet by remember { mutableStateOf(false) }
    var sortType by remember {
        val savedSort = preferences.getInt("sort_type", 0)
        mutableStateOf(when(savedSort) {
            0 -> SortType.NAME
            1 -> SortType.ID
            2 -> SortType.DATE
            else -> SortType.NAME
        })
    }
    val sortedBooks = when(sortType) {
        SortType.NAME -> books.sortedBy { it.name }
        SortType.ID -> books.sortedBy { it.id }
        SortType.DATE -> books.sortedByDescending { it.date }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = stringResource(R.string.library))
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showSortSheet = true
                }
            ) {
                Text(text = stringResource(R.string.sort))
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(sortedBooks) {book ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = book.name,
                        )

                        Text(
                            text = "ID: ${book.id}"
                        )

                        Text(
                            text = "Дата выхода: ${dateToString(book.date)}"
                        )
                    }
                }
            }
        }
    }

    if (showSortSheet) {
        SortBottomSheet(
            sortType = sortType,
            selectedSort = { newSortType ->
                sortType = newSortType
                showSortSheet = false
                val sortNum = when(sortType) {
                    SortType.NAME -> 0
                    SortType.ID -> 1
                    SortType.DATE -> 2
                }
                preferences.edit().putInt("sort_type", sortNum).apply()
            },
            toClosing = {
                showSortSheet = false
            }
        )
    }

    if (showOnboarding) {
        OnboardingBottomSheet(
            isFinished = {
                showOnboarding = false
                preferences.edit().putBoolean("onboarding_completed", true).apply()
            }
        )
    }

}