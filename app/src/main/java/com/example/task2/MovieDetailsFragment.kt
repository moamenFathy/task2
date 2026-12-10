package com.example.task2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.example.task2.databinding.FragmentMovieDetailsBinding

class MovieDetailsFragment : Fragment() {

    private lateinit var binding: FragmentMovieDetailsBinding
    private val args: MovieDetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentMovieDetailsBinding.inflate(inflater, container, false)
        initViews()
        events()
        return binding.root
    }

    private fun initViews() {
        val movie = args.movie
        binding.movieName.text = movie.title
        binding.movieYear.text = movie.year.toString()
        binding.movieRating.text = "★ ${movie.rating}"
        binding.movieDescription.text = movie.description

        Glide.with(this)
            .load(movie.image)
            .into(binding.movieImg)
    }

    private fun events() {
        binding.backBtn.setOnClickListener {
            findNavController().navigateUp()
        }
    }
}
