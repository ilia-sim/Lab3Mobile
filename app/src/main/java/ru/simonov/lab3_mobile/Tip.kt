package ru.simonov.lab3_mobile

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Tip(
    val dayNumber: Int,
    @StringRes val titleRes: Int,
    @StringRes val descRes: Int,
    @DrawableRes val imgRes: Int,
    @StringRes val fullDescRes: Int,
)
