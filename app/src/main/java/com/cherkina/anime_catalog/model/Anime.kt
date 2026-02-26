package com.cherkina.anime_catalog.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

class Anime (
    @StringRes val titleResourceId: Int,
    @StringRes val deskriptionResourceId: Int,
    @DrawableRes val imageResourceId :Int
)