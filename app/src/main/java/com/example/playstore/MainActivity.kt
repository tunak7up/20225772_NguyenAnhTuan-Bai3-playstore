package com.example.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup Suggested Games RecyclerView
        val rvSuggestedGames = findViewById<RecyclerView>(R.id.rvSuggestedGames)
        rvSuggestedGames.layoutManager = LinearLayoutManager(this)

        val suggestedGames = listOf(
            GameItem(
                android.R.drawable.sym_def_app_icon,
                "Mech Assemble: Zombie Swarm",
                "Action • Role Playing • Roguelike • Zombie",
                4.8,
                "624 MB"
            ),
            GameItem(
                android.R.drawable.sym_def_app_icon,
                "MU: Hồng Hoà Đạo",
                "Role Playing",
                4.8,
                "339 MB"
            ),
            GameItem(
                android.R.drawable.sym_def_app_icon,
                "War Inc: Rising",
                "Strategy • Tower defense",
                4.9,
                "231 MB"
            )
        )

        rvSuggestedGames.adapter = GameAdapter(suggestedGames)

        // Setup Recommended Apps RecyclerView
        val rvRecommendedApps = findViewById<RecyclerView>(R.id.rvRecommendedApps)
        rvRecommendedApps.layoutManager = LinearLayoutManager(
            this,
            LinearLayoutManager.HORIZONTAL,
            false
        )

        val recommendedApps = listOf(
            GameItem(android.R.drawable.sym_def_app_icon, "Suno", "AI Music", 4.5, "50 MB"),
            GameItem(android.R.drawable.sym_def_app_icon, "Claude", "AI Assistant", 4.7, "30 MB"),
            GameItem(android.R.drawable.sym_def_app_icon, "DramaBox", "Entertainment", 4.6, "80 MB")
        )

        rvRecommendedApps.adapter = GameAdapter(recommendedApps)
    }
}