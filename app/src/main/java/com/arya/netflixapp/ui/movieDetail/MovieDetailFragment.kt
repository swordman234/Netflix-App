package com.arya.netflixapp.ui.movieDetail

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.arya.netflixapp.R
import com.arya.netflixapp.databinding.FragmentMovieDetailBinding
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.PlayerConstants
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.options.IFramePlayerOptions
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MovieDetailFragment : Fragment() {

    private var _binding: FragmentMovieDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieDetailViewModel by viewModels()
    private val reviewAdapter = ReviewAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupClickListeners()
        setupWebView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        binding.rvReviews.layoutManager = LinearLayoutManager(requireContext())
        binding.rvReviews.adapter = reviewAdapter
    }

    private fun setupClickListeners() {
        binding.btnFavorite.setOnClickListener {
            viewModel.toggleFavorite()
        }
    }

    private fun setupWebView() {
        binding.webViewTrailer.settings.apply {
            javaScriptEnabled = true
            mediaPlaybackRequiresUserGesture = false  // allows autoplay
        }
    }

    private fun loadTrailer(key: String) {
        Log.d("MovieDetail", "loadTrailer: $key")
        val html = """
            <html>
            <body style="margin:0;padding:0;background:#000;">
                <iframe 
                    width="100%" 
                    height="100%" 
                    src="https://www.youtube.com/embed/$key?autoplay=1&controls=1&playsinline=1"
                    frameborder="0"
                    allow="autoplay; encrypted-media"
                    allowfullscreen>
                </iframe>
            </body>
            </html>
        """.trimIndent()
        binding.webViewTrailer.loadDataWithBaseURL(
            "https://www.youtube.com",
            html,
            "text/html",
            "utf-8",
            null
        )
        binding.webViewTrailer.visibility = View.VISIBLE
        binding.ivBackdrop.visibility = View.GONE
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.movie.collect { movie ->
                        movie?.let {
                            binding.tvTitle.text = it.title
                            binding.tvOverview.text = it.overview
                            binding.tvReleaseDate.text = getString(R.string.release_date, it.releaseDate)
                            binding.btnFavorite.text = if (it.isFavorite) {
                                getString(R.string.remove_from_favorite)
                            } else {
                                getString(R.string.add_to_favorite)
                            }
                            Glide.with(this@MovieDetailFragment)
                                .load("https://image.tmdb.org/t/p/w500${it.posterPath}")
                                .into(binding.ivPoster)

                            if (binding.webViewTrailer.visibility != View.VISIBLE) {
                                Glide.with(this@MovieDetailFragment)
                                    .load("https://image.tmdb.org/t/p/w780${it.backdropPath}")
                                    .into(binding.ivBackdrop)
                            }
                        }
                    }
                }
                launch {
                    viewModel.videos.collect { videos ->
                        val trailer = videos.find { it.site == "YouTube" && it.type == "Trailer" }
                            ?: videos.find { it.site == "YouTube" }
                        trailer?.let { loadTrailer(it.key) }
                    }
                }
                launch {
                    viewModel.reviews.collect { reviews ->
                        reviewAdapter.submitList(reviews)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        binding.webViewTrailer.destroy()
        super.onDestroyView()
        _binding = null
    }
}