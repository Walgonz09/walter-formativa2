package com.example.recycler_view

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TeamDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_team_details)

        val team = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("team", Team::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Team>("team")
        }

        team?.let {
            val teamLogoDetails: ImageView = findViewById(R.id.team_logo_details)
            val teamNameDetails: TextView = findViewById(R.id.team_name_details)
            val teamCityDetails: TextView = findViewById(R.id.team_city_details)
            val teamFoundationYearDetails: TextView = findViewById(R.id.team_foundation_year_details)
            val teamLeagueTitlesDetails: TextView = findViewById(R.id.team_league_titles_details)

            teamLogoDetails.setImageResource(it.logo)
            teamNameDetails.text = it.name
            teamCityDetails.text = getString(R.string.city_details, it.city)
            teamFoundationYearDetails.text = getString(R.string.foundation_year_details, it.foundationYear)
            teamLeagueTitlesDetails.text = getString(R.string.league_titles_details, it.leagueTitles)
        }
    }
}