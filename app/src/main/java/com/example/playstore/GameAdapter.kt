package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GameAdapter(private val gameList: List<GameItem>) :
    RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivGameIcon: ImageView = itemView.findViewById(R.id.ivGameIcon)
        val tvGameName: TextView = itemView.findViewById(R.id.tvGameName)
        val tvGameCategory: TextView = itemView.findViewById(R.id.tvGameCategory)
        val tvGameRating: TextView = itemView.findViewById(R.id.tvGameRating)
        val tvGameSize: TextView = itemView.findViewById(R.id.tvGameSize)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(view)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = gameList[position]
        holder.ivGameIcon.setImageResource(game.iconResId)
        holder.tvGameName.text = game.name
        holder.tvGameCategory.text = game.category
        holder.tvGameRating.text = game.rating.toString()
        holder.tvGameSize.text = game.size
    }

    override fun getItemCount(): Int = gameList.size
}