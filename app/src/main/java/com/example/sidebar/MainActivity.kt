package com.example.sidebar

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import com.example.sidebar.R

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize DrawerLayout
        drawerLayout = findViewById(R.id.drawerLayout)

        // Open drawer when hamburger icon is clicked
        val btnMenu: ImageView = findViewById(R.id.btnMenu)
        btnMenu.setOnClickListener {
            drawerLayout.openDrawer(findViewById(R.id.sidebarMenu))
        }

        // Sidebar menu items
        val aboutUs: LinearLayout = findViewById(R.id.nav_about)
        val faqs: LinearLayout = findViewById(R.id.nav_faqs)
        val logout: LinearLayout = findViewById(R.id.nav_logout)

        // Navigate to About Us page
        aboutUs.setOnClickListener {
            val intent = Intent(this, AboutUsActivity::class.java)
            startActivity(intent)
            drawerLayout.closeDrawers()
        }

        // Navigate to FAQs page
        faqs.setOnClickListener {
            val intent = Intent(this, FAQsActivity::class.java)
            startActivity(intent)
            drawerLayout.closeDrawers()
        }

        // Handle logout button
        logout.setOnClickListener {
            val dialog = LogoutDialogFragment {
                // TODO: Add your logout logic here (e.g., clear session or go to login screen)
                drawerLayout.closeDrawers()
            }
            dialog.show(supportFragmentManager, "LogoutDialog")
        }
    }

    override fun onBackPressed() {
        // Close drawer if open
        if (drawerLayout.isDrawerOpen(findViewById(R.id.sidebarMenu))) {
            drawerLayout.closeDrawers()
        } else {
            super.onBackPressed()
        }
    }
}
