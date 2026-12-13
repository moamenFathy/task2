package com.example.task2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.task2.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        initViews()
        return binding.root
    }

    private fun initViews() {
        val movies = listOf(

            Movie(
                title = "The Dark Knight",
                year = 2008,
                rating = 9.0,
                description = "Batman faces the Joker, a criminal mastermind who wants to create chaos in Gotham City.",
                image = "https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg",
                genres = listOf("Action", "Crime", "Thriller")
            ),

            Movie(
                title = "Inception",
                year = 2010,
                rating = 8.8,
                description = "A skilled thief enters people's dreams to steal secrets and is given an impossible mission.",
                image = "https://image.tmdb.org/t/p/w500/oYuLEt3zVCKq57qu2F8dT7NIa6f.jpg",
                genres = listOf("Sci-Fi", "Action", "Thriller")
            ),

            Movie(
                title = "Interstellar",
                year = 2014,
                rating = 8.7,
                description = "A team of astronauts travels through a wormhole to search for a new home for humanity.",
                image = "https://image.tmdb.org/t/p/w500/gEU2QniE6E77NI6lCU6MxlNBvIx.jpg",
                genres = listOf("Sci-Fi", "Drama", "Adventure")
            ),

            Movie(
                title = "Avengers: Endgame",
                year = 2019,
                rating = 8.4,
                description = "The Avengers unite for one final mission to restore the universe after a devastating loss.",
                image = "https://image.tmdb.org/t/p/w500/or06FN3Dka5tukK1e9sl16pB3iy.jpg",
                genres = listOf("Action", "Sci-Fi", "Adventure")
            ),

            Movie(
                title = "Spider-Man: No Way Home",
                year = 2021,
                rating = 8.2,
                description = "Peter Parker asks Doctor Strange for help, but the spell creates unexpected consequences.",
                image = "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1GPXvft6k4YLjm.jpg",
                genres = listOf("Action", "Adventure", "Sci-Fi")
            ),

            Movie(
                title = "The Batman",
                year = 2022,
                rating = 7.8,
                description = "Batman investigates a series of crimes that reveal corruption throughout Gotham City.",
                image = "https://image.tmdb.org/t/p/w500/74xTEgt7R36Fpooo50r9T25onhq.jpg",
                genres = listOf("Action", "Crime", "Drama", "Thriller")
            ),

            Movie(
                title = "Avatar: The Way of Water",
                year = 2022,
                rating = 7.5,
                description = "Jake Sully and his family explore the oceans of Pandora and face a new threat.",
                image = "https://image.tmdb.org/t/p/w500/t6HIqrRAclMCA60NsSmeqe9RmNV.jpg",
                genres = listOf("Action", "Sci-Fi", "Adventure")
            ),

            Movie(
                title = "Dune",
                year = 2021,
                rating = 8.0,
                description = "Paul Atreides travels to a dangerous desert planet that holds the most valuable resource in the universe.",
                image = "https://image.tmdb.org/t/p/w500/d5NXSklXo0qyIYkgV94XAgMIckC.jpg",
                genres = listOf("Sci-Fi", "Adventure", "Drama")
            ),

            Movie(
                title = "Joker",
                year = 2019,
                rating = 8.3,
                description = "A struggling comedian gradually transforms into the infamous criminal known as the Joker.",
                image = "https://image.tmdb.org/t/p/w500/udDclJoHjfjb8Ekgsd4FDteOkCU.jpg",
                genres = listOf("Drama", "Crime", "Thriller")
            ),

            Movie(
                title = "Coco",
                year = 2017,
                rating = 8.4,
                description = "A young boy enters the Land of the Dead and discovers his family's musical history.",
                image = "https://image.tmdb.org/t/p/w500/gGEsBPAijhVUFoiNpgZXqRVWJt2.jpg",
                genres = listOf("Animation", "Comedy", "Drama", "Adventure")
            )
        )


        val selectedCategory =
            arguments?.getString("selectedCategory")

        val filteredMovies = if (selectedCategory == null) {
            movies
        } else {
            movies.filter { movie ->
                movie.genres.contains(selectedCategory)
            }
        }

        binding.moviesRv.adapter = MoviesAdapter(filteredMovies)
    }
}