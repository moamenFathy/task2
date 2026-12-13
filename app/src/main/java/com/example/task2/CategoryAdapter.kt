package com.example.task2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.task2.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val categories: List<String>
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(
        val binding: ItemCategoryBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CategoryViewHolder {

        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CategoryViewHolder,
        position: Int
    ) {
        val category = categories[position]

        holder.binding.categoryName.text = category

        holder.binding.root.setOnClickListener { view ->

            val bundle = Bundle().apply {
                putString("selectedCategory", category)
            }

            view.findNavController().navigate(
                R.id.action_categoryFragment_to_homeFragment,
                bundle
            )
        }
    }

    override fun getItemCount(): Int {
        return categories.size
    }
}