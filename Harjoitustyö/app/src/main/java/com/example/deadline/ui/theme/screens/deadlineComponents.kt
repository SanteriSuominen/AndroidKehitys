package com.example.deadline.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deadline.R
import com.example.deadline.model.Category
import com.example.deadline.ui.theme.*

private val OmarchyFont = FontFamily(
    Font(R.font.omarchy)
)

fun getCategoryColor(category: Category): Color {
    return when (category) {
        Category.SCHOOL -> SchoolBlue
        Category.WORK -> WorkPurple
        Category.HOME -> HomeGreen
        Category.OTHER -> OtherOrange
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeadlineTopBar(
    title: String,
    onBack: (() -> Unit)? = null
) {
    Column {

        if (title == "Deadline") {

            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "DEADLINE",
                        fontFamily = OmarchyFont,
                        fontSize = 30.sp,
                        color = OutlineOrange
                    )
                },
                windowInsets = WindowInsets(0, 0, 0, 0),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF292929)
                )
            )

        } else {

            TopAppBar(
                title = {
                    Text(title)
                },
                navigationIcon = {
                    if (onBack != null) {
                        TextButton(onClick = onBack) {
                            Text(
                                text = "←",
                                color = OutlineOrange
                            )
                        }
                    }
                },
                windowInsets = WindowInsets(0, 0, 0, 0),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF292929),
                    titleContentColor = TextWhite
                )
            )
        }

        HorizontalDivider(
            thickness = 2.dp,
            color = OutlineOrange
        )
    }
}