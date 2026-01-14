package com.example.welanpetproj

import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.welanpetproj.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedPreferences = requireContext().getSharedPreferences(
            "app_preferences",
            Context.MODE_PRIVATE
        )

        displayAppVersion()

        setupClickListeners()

        loadSettings()
    }

    private fun displayAppVersion() {
        val versionName = try {
            requireContext().packageManager
                .getPackageInfo(requireContext().packageName, 0).versionName
        } catch (e: Exception) {
            "невідомо"
        }

        binding.textViewVersion.text = getString(R.string.settings_version, versionName)
    }

    private fun setupClickListeners() {
        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit()
                .putBoolean("notifications_enabled", isChecked)
                .apply()

            if (isChecked) {
                Toast.makeText(requireContext(), "Сповіщення увімкнено", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Сповіщення вимкнено", Toast.LENGTH_SHORT).show()
            }
        }

        binding.switchDarkTheme.setOnCheckedChangeListener { _, isChecked ->
            sharedPreferences.edit()
                .putBoolean("dark_theme_enabled", isChecked)
                .apply()

            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                Toast.makeText(requireContext(), "Темна тема увімкнена", Toast.LENGTH_SHORT).show()
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                Toast.makeText(requireContext(), "Темна тема вимкнена", Toast.LENGTH_SHORT).show()
            }
        }

        binding.buttonAbout.setOnClickListener {
            showAboutDialog()
        }
    }

    private fun loadSettings() {
        val notificationsEnabled = sharedPreferences.getBoolean("notifications_enabled", true)
        val darkThemeEnabled = sharedPreferences.getBoolean("dark_theme_enabled", true)

        binding.switchNotifications.isChecked = notificationsEnabled
        binding.switchDarkTheme.isChecked = darkThemeEnabled
    }

    private fun showAboutDialog() {
        val versionName = try {
            requireContext().packageManager
                .getPackageInfo(requireContext().packageName, 0).versionName
        } catch (e: Exception) {
            "невідомо"
        }

        AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.settings_about))
            .setMessage("WelanPetProj\n\nВерсія: $versionName\n\nВаш надійний додаток.")
            .setPositiveButton("ОК") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}