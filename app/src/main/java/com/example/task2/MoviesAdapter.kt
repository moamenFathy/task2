package com.example.task2

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.task2.databinding.ItemMovieBinding

class MoviesAdapter(private val movies: List<Movie>) : RecyclerView.Adapter<MoviesAdapter.MovieViewHolder>() {

    class MovieViewHolder(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        holder.binding.movieName.text = movies[position].title
        holder.binding.movieRating.text = movies[position].rating.toString()
        Glide.with(holder.itemView.context)
            .load(movies[position].image)
            .into(holder.binding.movieImg)

        holder.binding.root.setOnClickListener { view ->
            val action = HomeFragmentDirections.actionNavToMovieDetails(movies[position])
            view.findNavController().navigate(action)
        }
    }

    override fun getItemCount(): Int = movies.size
}
