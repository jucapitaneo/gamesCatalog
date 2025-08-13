package com.example.gamescatalog

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.gamescatalog.BuildConfig
import androidx.recyclerview.widget.GridLayoutManager
import com.example.gamescatalog.databinding.ActivityCatalogBinding
import com.example.gamescatalog.network.RawgClient
import com.example.gamescatalog.ui.GameAdapter
import kotlinx.coroutines.launch

class CatalogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatalogBinding
    private val adapter = GameAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCatalogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // E-mail vindo da tela de Login
        val email = intent.getStringExtra("USER_EMAIL") ?: ""
        binding.tvEmail.text = email

        // Grid com 2 colunas (igual ao protótipo)
        binding.rvGames.layoutManager = GridLayoutManager(this, 2)
        binding.rvGames.adapter = adapter

        // Carrega exatamente 12 jogos
        fetchGames()
    }

    private fun fetchGames() {
        binding.progress.visibility = View.VISIBLE

        lifecycleScope.launch {
            try {
                val response = RawgClient.api.getGames(
                    apiKey = BuildConfig.RAWG_API_KEY,
                    pageSize = 12,
                    ordering = "-rating"
                )
                adapter.setItems(response.results)
            } catch (e: Exception) {
                Toast.makeText(this@CatalogActivity, "Erro: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                binding.progress.visibility = View.GONE
            }
        }
    }
}
