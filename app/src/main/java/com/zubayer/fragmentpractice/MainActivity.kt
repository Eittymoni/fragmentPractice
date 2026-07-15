package com.zubayer.fragmentpractice

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.zubayer.fragmentpractice.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Drawer Toggle
        val toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Bottom Navigation
        binding.bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.home -> {
                    replaceFragment(HomeFragment())
                    true
                }

                R.id.search -> {
                    replaceFragment(SearchFragment())
                    true
                }

                else -> false
            }
        }

        // প্রথমবার App চালু হলে শুধু Home Fragment Load হবে
        if (savedInstanceState == null) {
            binding.bottomNav.selectedItemId = R.id.home
        }

        // Navigation Drawer
        binding.navigationView.setNavigationItemSelectedListener {

            when (it.itemId) {

                R.id.home -> {
                    binding.bottomNav.selectedItemId = R.id.home
                }

                R.id.search -> {
                    binding.bottomNav.selectedItemId = R.id.search
                }

                R.id.add -> {
                    Toast.makeText(this, "Add Clicked", Toast.LENGTH_SHORT).show()
                }

                R.id.settings -> {
                    Toast.makeText(this, "Settings Clicked", Toast.LENGTH_SHORT).show()
                }

                R.id.logout -> {
                    Toast.makeText(this, "Logout Clicked", Toast.LENGTH_SHORT).show()
                }
            }

            binding.drawerLayout.closeDrawer(GravityCompat.START)
            true
        }
    }

    private fun replaceFragment(fragment: androidx.fragment.app.Fragment) {

        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}