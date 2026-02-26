package com.cherkina.anime_catalog.data

import com.cherkina.anime_catalog.R
import com.cherkina.anime_catalog.model.Anime

class Datasource {
    fun loadAnimeList(): List<Anime>{
        return listOf(
            Anime(
                titleResourceId = R.string.anime1,
                deskriptionResourceId = R.string.anime1_description,
                imageResourceId = R.drawable.anime1
            ),
            Anime(
                titleResourceId = R.string.anime2,
                deskriptionResourceId = R.string.anime2_description,
                imageResourceId = R.drawable.anime2
        )
            ,
            Anime(
                titleResourceId = R.string.anime3,
                deskriptionResourceId = R.string.anime3_description,
                imageResourceId = R.drawable.anime3
            )
            ,
            Anime(
                titleResourceId = R.string.anime4,
                deskriptionResourceId = R.string.anime4_description,
                imageResourceId = R.drawable.anime4
            )
            ,
            Anime(
                titleResourceId = R.string.anime5,
                deskriptionResourceId = R.string.anime5_description,
                imageResourceId = R.drawable.anime5
            )
            ,
            Anime(
                titleResourceId = R.string.anime6,
                deskriptionResourceId = R.string.anime6_description,
                imageResourceId = R.drawable.anime6
            )
            ,
            Anime(
                titleResourceId = R.string.anime7,
                deskriptionResourceId = R.string.anime7_description,
                imageResourceId = R.drawable.anime7
            )
            ,
            Anime(
                titleResourceId = R.string.anime8,
                deskriptionResourceId = R.string.anime8_description,
                imageResourceId = R.drawable.anime8
            )
            ,
            Anime(
                titleResourceId = R.string.anime9,
                deskriptionResourceId = R.string.anime9_description,
                imageResourceId = R.drawable.anime9
            )
            ,
            Anime(
                titleResourceId = R.string.anime10,
                deskriptionResourceId = R.string.anime10_description,
                imageResourceId = R.drawable.anime10
            )
        )
    }
}