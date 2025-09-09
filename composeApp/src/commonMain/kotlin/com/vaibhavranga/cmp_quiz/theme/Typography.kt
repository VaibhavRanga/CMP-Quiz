package com.vaibhavranga.cmp_quiz.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import cmp_quiz.composeapp.generated.resources.Inter_18pt_Medium
import cmp_quiz.composeapp.generated.resources.Inter_18pt_Regular
import cmp_quiz.composeapp.generated.resources.Lato_Bold
import cmp_quiz.composeapp.generated.resources.Lato_Regular
import cmp_quiz.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.Font

val Lato
    @Composable get() = FontFamily(
        Font(
            resource = Res.font.Lato_Regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.Lato_Bold,
            weight = FontWeight.Bold
        )
    )


val Inter
    @Composable get() = FontFamily(
        Font(
            resource = Res.font.Inter_18pt_Regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.Inter_18pt_Medium,
            weight = FontWeight.Medium
        )
    )

val Typography
    @Composable get() = Typography(
        bodyLarge = TextStyle(
            fontFamily = Inter,
            fontWeight = FontWeight.Normal,
            fontSize = 18.sp,
            lineHeight = 20.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = Inter,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 18.sp
        ),
        titleMedium = TextStyle(
            fontFamily = Lato,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 28.sp
        ),
        titleSmall = TextStyle(
            fontFamily = Lato,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 20.sp
        )
    )