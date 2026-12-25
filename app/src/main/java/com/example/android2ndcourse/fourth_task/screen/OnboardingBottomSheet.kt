package com.example.android2ndcourse.fourth_task.screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.android2ndcourse.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingBottomSheet(isFinished: () -> Unit) {

    var currentImage by remember { mutableStateOf(0) }
    val images = listOf(
        R.drawable.first,
        R.drawable.second,
        R.drawable.therd,
        R.drawable.fourth,
        R.drawable.fifth,
    )

    ModalBottomSheet(
        onDismissRequest = {},
        sheetState = rememberModalBottomSheetState(
            skipPartiallyExpanded = true,
            confirmValueChange = {newValue ->
                newValue != SheetValue.Hidden
            }
        ),
        content = {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    for (i in 0..4) {
                        Box(
                            modifier = Modifier
                                .padding(8.dp)
                                .size(8.dp)
                                .background(
                                    color = if (i == currentImage) {
                                        Color.DarkGray
                                    } else {
                                        Color.LightGray
                                    },
                                    shape = CircleShape
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                AnimatedContent(
                    targetState = currentImage,
                    transitionSpec = {
                        if (initialState < targetState) {
                            slideInHorizontally { width -> width } togetherWith slideOutHorizontally { width -> -width }
                        } else {
                            slideInHorizontally { width -> -width } togetherWith slideOutHorizontally { width -> width }
                        }
                    }
                ) { img ->
                    Image(
                        painter = painterResource(images[img]),
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {currentImage--},
                        enabled = currentImage > 0
                    ) {
                        Text(text = stringResource(R.string.back_button))
                    }

                    Button(
                        onClick = {
                            if (currentImage == 4) {
                                isFinished()
                            } else {
                                currentImage++
                            }
                        },
                        enabled = true
                    ) {
                        if (currentImage < 4) {
                            Text(text = stringResource(R.string.next_button))
                        } else {
                            Text(text = stringResource(R.string.end_button))
                        }
                    }
                }
            }
        }
    )
}