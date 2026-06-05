package com.arya.netflixapp.ui.movieList

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.arya.netflixapp.R
import com.arya.netflixapp.domain.model.Genre

class GenreAdapter(private val onGenreClick: (Genre?) -> Unit) : ListAdapter<Genre, GenreAdapter.GenreViewHolder>(GenreDiffCallback()) {

    private var selectedGenreId: Int? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GenreViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_genre, parent, false) as android.widget.TextView
        return GenreViewHolder(view)
    }

    override fun onBindViewHolder(holder: GenreViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class GenreViewHolder(private val view: android.widget.TextView) : RecyclerView.ViewHolder(view) {
        fun bind(genre: Genre) {
            view.text = genre.name
            val isSelected = selectedGenreId == genre.id
            view.setBackgroundResource(if (isSelected) R.drawable.bg_genre_selected else R.drawable.bg_genre_unselected)
            
            view.setOnClickListener {
                selectedGenreId = if (selectedGenreId == genre.id) null else genre.id
                notifyDataSetChanged()
                onGenreClick(if (selectedGenreId == null) null else genre)
            }
        }
    }

    class GenreDiffCallback : DiffUtil.ItemCallback<Genre>() {
        override fun areItemsTheSame(oldItem: Genre, newItem: Genre): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Genre, newItem: Genre): Boolean = oldItem == newItem
    }
}
