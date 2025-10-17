package com.example.recycler_view

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TeamAdapter(
    private val teamList: List<Team>,
    private val context: Context
) : RecyclerView.Adapter<TeamAdapter.TeamViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeamViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_team, parent, false)
        return TeamViewHolder(view)
    }

    override fun onBindViewHolder(holder: TeamViewHolder, position: Int) {
        val team = teamList[position]
        holder.bind(team)
    }

    override fun getItemCount(): Int = teamList.size

    inner class TeamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val teamLogo: ImageView = itemView.findViewById(R.id.team_logo)
        private val teamName: TextView = itemView.findViewById(R.id.team_name)
        private val teamCity: TextView = itemView.findViewById(R.id.team_city)
        private val detailsButton: Button = itemView.findViewById(R.id.details_button)

        fun bind(team: Team) {
            teamLogo.setImageResource(team.logo)
            teamName.text = team.name
            teamCity.text = team.city

            detailsButton.setOnClickListener {
                val intent = Intent(context, TeamDetailsActivity::class.java)
                intent.putExtra("team", team)
                context.startActivity(intent)
            }
        }
    }
}