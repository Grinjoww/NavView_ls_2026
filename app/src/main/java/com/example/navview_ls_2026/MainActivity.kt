package com.example.navview_ls_2026

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = host.navController

        // NavigationUI: Toolbar y NavigationView (diapositiva 18)
        val config = AppBarConfiguration(
            setOf(R.id.homeFragment,
                R.id.clientesFragment,
                R.id.productosFragment,
                R.id.noticiasFragment,
                R.id.revistasFragment,
                R.id.videosFragment,
                R.id.tiktokFragment),
            drawer
        )
        NavigationUI.setupWithNavController(toolbar, navController, config)
        NavigationUI.setupWithNavController(navView, navController)

        // Atrás: cerrar primero el menú lateral (diapositiva 22)
        val closeDrawer = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                drawer.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, closeDrawer)
        drawer.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerSlide(view: View, offset: Float) {
                closeDrawer.isEnabled = offset > 0f
            }
            override fun onDrawerClosed(view: View) {
                closeDrawer.isEnabled = false
            }
        })
        closeDrawer.isEnabled = drawer.isDrawerVisible(GravityCompat.START)

        // Acciones adicionales de la Toolbar (diapositiva 24)
        toolbar.inflateMenu(R.menu.toolbar_menu)
        toolbar.setOnMenuItemClickListener { item ->
            if (item.itemId == R.id.action_info) {
                Toast.makeText(this, "Mi App", Toast.LENGTH_SHORT).show()
                true
            } else false
        }

        // Insets: las barras del sistema no tapan el contenido (diapositiva 26)
        val content = findViewById<View>(R.id.main_content)
        ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                or WindowInsetsCompat.Type.displayCutout())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }
}
