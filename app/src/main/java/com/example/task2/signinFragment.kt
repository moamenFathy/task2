package com.example.task2

import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.task2.databinding.FragmentSigninBinding

class SigninFragment : Fragment() {

    private lateinit var binding: FragmentSigninBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSigninBinding.inflate(inflater, container, false)
        events()
        return binding.root
    }

    private fun events() {
        binding.tvSignup.setOnClickListener {
            login()
            findNavController().navigate(R.id.action_signin_to_signup)
        }

        binding.signinBtn.setOnClickListener {
            login()
            findNavController().navigate(R.id.action_signinFragment_to_homeFragment)
        }
    }

    private fun login() {
        val sharedPreferences = requireActivity().getSharedPreferences("MovieAppSharedPref", MODE_PRIVATE)
        sharedPreferences.edit().putBoolean("isLoggedIn", true).apply()
    }
}
