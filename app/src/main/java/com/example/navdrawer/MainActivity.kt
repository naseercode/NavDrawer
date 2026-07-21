package com.example.navdrawer

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.navdrawer.databinding.ActivityMainBinding
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolBar)

        toggle = ActionBarDrawerToggle(this,binding.drawerLayout,binding.toolBar,R.string.open,R.string.close)

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navigationView.setNavigationItemSelectedListener{item ->

            val targetFragment = when(item.itemId)
            {
                R.id.dashBoard -> DashboardFragment()
                R.id.documents ->  DocumentsFragment()
                R.id.flashcards ->  FlashcardsFragment()
                R.id.profile ->  ProfileFragment()
                else -> DashboardFragment()

            }
            supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer,targetFragment).commit()

            binding.toolBar.title=item.title
            binding.drawerLayout.closeDrawer(GravityCompat.START)

            true
    }
        if (savedInstanceState==null)
        {
            supportFragmentManager.beginTransaction().replace(R.id.fragmentContainer,DashboardFragment()).commit()

            binding.navigationView.setCheckedItem(R.id.dashBoard)
            binding.toolBar.title=binding.navigationView.checkedItem?.title


        }
    }



    override fun onBackPressed() {
        if(binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        }
        else{
            super.onBackPressed()
        }
    }
}