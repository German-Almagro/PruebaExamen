package com.example.pruebaexamen
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.setupWithNavController
import com.example.pruebaexamen.databinding.ActivityMainBinding
import com.example.pruebaexamen.viewmodels.ListViewModel
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private val listViewModel: ListViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
        setSupportActionBar(binding.toolbar)
        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.drawer_open, R.string.drawer_close
        )
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()
        binding.bottomNavigation.setupWithNavController(navController)
        binding.navigationView.setNavigationItemSelectedListener { item ->
            if (item.itemId == R.id.menu_logout) {
                val opciones = NavOptions.Builder()
                    .setPopUpTo(R.id.nav_graph, true)
                    .build()
                navController.navigate(R.id.loginFragment, null, opciones)
            } else {
                NavigationUI.onNavDestinationSelected(item, navController)
            }
            binding.drawerLayout.closeDrawers()
            true
        }
        navController.addOnDestinationChangedListener { _, destination, _ ->
            val enLogin = destination.id == R.id.loginFragment
            binding.appBarLayout.visibility = if (enLogin) View.GONE else View.VISIBLE
            binding.bottomNavigation.visibility = if (enLogin) View.GONE else View.VISIBLE
            val modoDrawer = if (enLogin) {
                DrawerLayout.LOCK_MODE_LOCKED_CLOSED
            } else {
                DrawerLayout.LOCK_MODE_UNLOCKED
            }
            binding.drawerLayout.setDrawerLockMode(modoDrawer)
            supportActionBar?.title = destination.label
            invalidateOptionsMenu()
        }
    }
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.toolbar, menu)
        val searchView = menu.findItem(R.id.action_search).actionView as SearchView
        searchView.queryHint = getString(R.string.search_hint)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean = false
            override fun onQueryTextChange(newText: String?): Boolean {
                listViewModel.setSearchText(newText ?: "")
                return true
            }
        })
        return true
    }
    override fun onPrepareOptionsMenu(menu: Menu): Boolean {
        val enLista = navController.currentDestination?.id == R.id.listFragment
        menu.findItem(R.id.action_search)?.isVisible = enLista
        menu.findItem(R.id.action_sort)?.isVisible = enLista
        return super.onPrepareOptionsMenu(menu)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_sort -> {
                listViewModel.toggleSort()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}