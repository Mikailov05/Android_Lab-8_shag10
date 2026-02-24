package com.mikailov.sportscatalog.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Sport(
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)