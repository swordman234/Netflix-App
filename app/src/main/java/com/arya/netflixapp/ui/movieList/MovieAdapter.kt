package com.arya.netflixapp.ui.movieList

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.arya.netflixapp.databinding.ItemLoadingBinding
import com.arya.netflixapp.databinding.ItemMovieBinding
import com.arya.netflixapp.domain.model.Movie

class MovieAdapter(private val onMovieClick: (Movie) -> Unit) : 
    ListAdapter<MovieListItem, RecyclerView.ViewHolder>(MovieDiffCallback()) {

    companion object {
        private const val VIEW_TYPE_MOVIE = 0
        private const val VIEW_TYPE_LOADING = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is MovieListItem.MovieItem -> VIEW_TYPE_MOVIE
            is MovieListItem.LoadingItem -> VIEW_TYPE_LOADING
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_MOVIE -> {
                val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                MovieViewHolder(binding, onMovieClick)
            }
            VIEW_TYPE_LOADING -> {
                val binding = ItemLoadingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                LoadingViewHolder(binding)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        if (holder is MovieViewHolder && item is MovieListItem.MovieItem) {
            holder.bind(item.movie)
        }
    }

    class MovieViewHolder(
        private val binding: ItemMovieBinding,
        private val onMovieClick: (Movie) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: Movie) {
            binding.tvTitle.text = movie.title
            binding.tvOverview.text = movie.overview
            
            val imageUrl = "https://image.tmdb.org/t/p/w500${movie.posterPath}"
            Log.d("MovieAdapter", "Loading image for ${movie.title}: $imageUrl")
            
            Glide.with(binding.ivPoster.context)
                .load(imageUrl)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(binding.ivPoster)

            binding.root.setOnClickListener { onMovieClick(movie) }
        }
    }

    class LoadingViewHolder(binding: ItemLoadingBinding) : RecyclerView.ViewHolder(binding.root)

    class MovieDiffCallback : DiffUtil.ItemCallback<MovieListItem>() {
        override fun areItemsTheSame(oldItem: MovieListItem, newItem: MovieListItem): Boolean {
            return when {
                oldItem is MovieListItem.MovieItem && newItem is MovieListItem.MovieItem -> 
                    oldItem.movie.id == newItem.movie.id
                oldItem is MovieListItem.LoadingItem && newItem is MovieListItem.LoadingItem -> true
                else -> false
            }
        }

        override fun areContentsTheSame(oldItem: MovieListItem, newItem: MovieListItem): Boolean {
            return oldItem == newItem
        }
    }
}
