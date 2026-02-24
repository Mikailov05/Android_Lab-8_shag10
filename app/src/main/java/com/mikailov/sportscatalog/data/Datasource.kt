package com.mikailov.sportscatalog.data

import com.mikailov.sportscatalog.R
import com.mikailov.sportscatalog.model.Sport



class Datasource {
    fun loadSports(): List<Sport> {
        return listOf(
            Sport(R.string.sport_boxing, R.string.desc_boxing, R.drawable.boxing),
            Sport(R.string.sport_football, R.string.desc_football, R.drawable.football),
            Sport(R.string.sport_basketball, R.string.desc_basketball, R.drawable.basketball),
            Sport(R.string.sport_tennis, R.string.desc_tennis, R.drawable.tennis),
            Sport(R.string.sport_volleyball, R.string.desc_volleyball, R.drawable.volleyball),
            Sport(R.string.sport_swimming, R.string.desc_swimming, R.drawable.swimming),
            Sport(R.string.sport_running, R.string.desc_running, R.drawable.running),
            Sport(R.string.sport_gymnastics, R.string.desc_gymnastics, R.drawable.gymnastics),
            Sport(R.string.sport_judo, R.string.desc_judo, R.drawable.judo),
            Sport(R.string.sport_cycling, R.string.desc_cycling, R.drawable.cycling)
        )
    }
}