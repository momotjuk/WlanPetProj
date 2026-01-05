package com.example.welanpetproj

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.welanpetproj.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.buttonLogin.setOnClickListener {
            handleLogin()
        }

        binding.textViewRegister.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Перехід на екран реєстрації...",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun handleLogin() {
        binding.buttonLogin.isEnabled = false

        binding.editTextEmail.error = null
        binding.editTextPassword.error = null

        val email = binding.editTextEmail.text.toString()
        val password = binding.editTextPassword.text.toString()

        var isValid = true

        if (!isValidEmail(email)) {
            binding.editTextEmail.error = "Некоректний email"
            isValid = false
        }

        if (!isValidPassword(password)) {
            binding.editTextPassword.error = "Пароль має бути не менше 6 символів"
            isValid = false
        }

        if (isValid) {
            Toast.makeText(requireContext(), "Вхід виконано!", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_loginFragment_to_helloFragment)
        } else {
            binding.buttonLogin.isEnabled = true
        }
    }


    private fun isValidEmail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
