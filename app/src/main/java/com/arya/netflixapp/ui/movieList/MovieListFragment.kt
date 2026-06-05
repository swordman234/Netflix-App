package com.arya.netflixapp.ui.movieList

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.arya.netflixapp.R
import com.arya.netflixapp.databinding.FragmentMovieListBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MovieListFragment : Fragment() {

    private var _binding: FragmentMovieListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MovieListViewModel by viewModels()
    private lateinit var movieAdapter: MovieAdapter
    private lateinit var genreAdapter: GenreAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupAdapters()
        setupRecyclerViews()
        setupClickListeners()
        observeViewModel()
    }

    private fun setupAdapters() {
        movieAdapter = MovieAdapter { movie ->
            val bundle = Bundle().apply {
                putInt("movieId", movie.id)
            }
            findNavController().navigate(R.id.action_movieListFragment_to_movieDetailFragment, bundle)
        }

        genreAdapter = GenreAdapter { genre ->
            viewModel.selectGenre(genre)
        }
    }

    private fun setupClickListeners() {
        binding.fabFavorites.setOnClickListener {
            findNavController().navigate(R.id.action_movieListFragment_to_favoriteMoviesFragment)
        }
    }

    private fun setupRecyclerViews() {
        binding.rvMovies.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMovies.adapter = movieAdapter

        binding.rvMovies.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
                val visibleItemCount = layoutManager.childCount
                val totalItemCount = layoutManager.itemCount
                val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()

                if (!viewModel.isLoading.value) {
                    if ((visibleItemCount + firstVisibleItemPosition) >= totalItemCount
                        && firstVisibleItemPosition >= 0
                    ) {
                        viewModel.loadNextPage()
                    }
                }
            }
        })

        binding.rvGenres.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvGenres.adapter = genreAdapter
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    kotlinx.coroutines.flow.combine(viewModel.movies, viewModel.isLoading) { movies, isLoading ->
                        val items = mutableListOf<MovieListItem>()
                        items.addAll(movies.map { MovieListItem.MovieItem(it) })
                        if (isLoading && movies.isNotEmpty()) {
                            items.add(MovieListItem.LoadingItem)
                        }
                        Pair(items, isLoading)
                    }.collect { (items, isLoading) ->
                        movieAdapter.submitList(items)
                        
                        // Show center progress bar only if list is empty and loading
                        val movies = items.filterIsInstance<MovieListItem.MovieItem>()
                        binding.progressBar.visibility = if (isLoading && movies.isEmpty()) View.VISIBLE else View.GONE
                        
                        binding.tvEmpty.visibility = if (movies.isEmpty() && !isLoading) View.VISIBLE else View.GONE
                    }
                }
                launch {
                    viewModel.genres.collect { genres ->
                        genreAdapter.submitList(genres)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
