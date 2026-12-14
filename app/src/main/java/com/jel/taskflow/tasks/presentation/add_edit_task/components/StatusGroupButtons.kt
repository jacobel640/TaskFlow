package com.jel.taskflow.tasks.presentation.add_edit_task.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jel.taskflow.R
import com.jel.taskflow.tasks.domain.model.enums.Status
import com.jel.taskflow.tasks.presentation.extensions.labelRes

@Composable
fun StatusGroupButtons(
    modifier: Modifier = Modifier,
    status: Status,
    onStatusChanged: (Status) -> Unit
) {
    Column(modifier = modifier) {
        Text(
            modifier = Modifier.padding(horizontal = 10.dp),
            text = stringResource(R.string.status),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.outline,
        )
        // the row marks its buttons as one radio group for TalkBack, and each button shows a
        // check icon while it is selected
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier
                .padding(horizontal = 4.dp)
                .fillMaxWidth()
        ) {
            Status.entries.forEachIndexed { index, entry ->
                SegmentedButton(
                    selected = entry == status,
                    onClick = { onStatusChanged(entry) },
                    shape = SegmentedButtonDefaults.itemShape(
                        index = index,
                        count = Status.entries.size
                    ),
                    colors = SegmentedButtonDefaults.colors(
                        activeContainerColor = MaterialTheme.colorScheme.primary,
                        activeContentColor = MaterialTheme.colorScheme.onPrimary,
                        activeBorderColor = MaterialTheme.colorScheme.primary,
                        inactiveContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                        inactiveBorderColor = MaterialTheme.colorScheme.surfaceContainer
                    ),
                    label = {
                        Text(
                            text = stringResource(entry.labelRes),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                )
            }
        }
    }
}
