package com.example.gamescatalog.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.gamescatalog.R
import com.example.gamescatalog.models.Game

class GameAdapter : RecyclerView.Adapter<GameAdapter.VH>() {

    private val items = mutableListOf<Game>()

    fun setItems(newItems: List<Game>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivCover: ImageView = view.findViewById(R.id.ivCover)
        val tvTitle: TextView = view.findViewById(R.id.tvTitleItem)
        val tvGenre: TextView = view.findViewById(R.id.tvGenre)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_game, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val game = items[position]
        holder.tvTitle.text = game.name
        holder.tvGenre.text = game.genres?.joinToString { it.name } ?: "—"
        holder.tvRating.text = "${game.rating} ★"

        Glide.with(holder.ivCover.context)
            .load(game.background_image)
            .placeholder(R.drawable.placeholder_gray)
            .centerCrop()
            .into(holder.ivCover)
    }

    override fun getItemCount() = items.size
}
// Adapter para exibir a lista de jogos no RecyclerView
// Utiliza Glide para carregar imagens de fundo e exibir informações como título, gênero e classificação

