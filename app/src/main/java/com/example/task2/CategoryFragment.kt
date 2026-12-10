package com.example.task2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.task2.databinding.FragmentCategoryBinding

class CategoryFragment : Fragment() {

    private lateinit var binding: FragmentCategoryBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCategoryBinding.inflate(inflater, container, false)
        initViews()
        return binding.root
    }

    private fun initViews() {
        val categories = listOf(
            "Action",
            "Sci-Fi",
            "Drama",
            "Comedy",
            "Animation",
            "Crime",
            "Adventure",
            "Thriller"
        )
        binding.categoriesRv.adapter = CategoryAdapter(categories)
    }
}
