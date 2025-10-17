package com.example.recycler_view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var teamAdapter: TeamAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val teamList = listOf(
            Team("Real Madrid", "Madrid", 1902, 35, R.drawable.ic_launcher_background),
            Team("FC Barcelona", "Barcelona", 1899, 27, R.drawable.ic_launcher_background),
            Team("Atlético Madrid", "Madrid", 1903, 11, R.drawable.ic_launcher_background),
            Team("Sevilla FC", "Sevilla", 1890, 1, R.drawable.ic_launcher_background),
            Team("Valencia CF", "Valencia", 1919, 6, R.drawable.ic_launcher_background),
            Team("Athletic Bilbao", "Bilbao", 1898, 8, R.drawable.ic_launcher_background)
        )

        teamAdapter = TeamAdapter(teamList, this)
        recyclerView.adapter = teamAdapter
    }
}