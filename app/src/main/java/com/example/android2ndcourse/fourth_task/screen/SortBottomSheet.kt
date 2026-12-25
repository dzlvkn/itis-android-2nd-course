package com.example.android2ndcourse.fourth_task.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.android2ndcourse.R
import com.example.android2ndcourse.fourth_task.model.SortType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SortBottomSheet(sortType: SortType, selectedSort: (SortType) -> Unit, toClosing: () -> Unit) {
    ModalBottomSheet(
        onDismissRequest = toClosing,
        content = {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text(text = stringResource(R.string.sort_title))

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = sortType == SortType.NAME,
                        onClick = {
                            selectedSort(SortType.NAME)
                        }
                    )

                    Text(text = stringResource(R.string.sort_by_name))

                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = sortType == SortType.ID,
                        onClick = {
                            selectedSort(SortType.ID)
                        }
                    )

                    Text(text = stringResource(R.string.sort_by_id))

                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = sortType == SortType.DATE,
                        onClick = {
                            selectedSort(SortType.DATE)
                        }
                    )

                    Text(text = stringResource(R.string.sort_by_date))

                }

            }
        }
    )
}