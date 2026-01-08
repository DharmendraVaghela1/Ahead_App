package com.example.ahead.ui

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.bumptech.glide.Glide
import com.example.ahead.R
import com.example.ahead.adapter.AppAdapter
import com.example.ahead.viewModel.NavigationViewModel
import com.example.ahead.databinding.ActivityMainBinding
import com.example.ahead.model.MenuItem

class MainActivity : AppCompatActivity() {
    private val viewModel: NavigationViewModel by viewModels()
    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    private var category: Map<String, List<MenuItem>>  = mapOf()
    private var isClicked: Boolean  = false



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        observeData()

        // Call API
        viewModel.fetchNavigation("B179086bb56c32731633335762")

        actionListioner()
    }

    private fun actionListioner() {
        binding.btnSeeMore.setOnClickListener {
            if (!isClicked){
                isClicked = true
                binding.rvApps.adapter = AppAdapter(this, category["APPS"]!!, isClicked)
                binding.txtSeeMore.text = getString(R.string.see_less)
            }
            else{
                isClicked = false
                binding.rvApps.adapter = AppAdapter(this, category["APPS"]!!, isClicked)
                binding.txtSeeMore.text = getString(R.string.see_more)
            }
        }
    }

    private fun observeData() {
        viewModel.loading.observe(this) { isLoading ->
            // Show/hide loading indicator
            if (isLoading) {
                // progressBar.visibility = View.VISIBLE
                binding.progressCircular.visibility = View.VISIBLE
                binding.rootCL.visibility = View.GONE
            } else {
                // progressBar.visibility = View.GONE
                binding.progressCircular.visibility = View.GONE
                binding.rootCL.visibility = View.VISIBLE
            }
        }

        viewModel.navigationData.observe(this) { response ->
            Log.d("Navigation", "User: $response")
            Glide.with(this)
                .load(response.result.user_photo)
                .circleCrop()
                .into(binding.profileImage)

            binding.txtUserName.text = response.result.title
            val list = mutableListOf<MenuItem>()

            for (i in 2..3) {
                list.add(response.result.menus[i])
            }

            binding.rvOthers.layoutManager = GridLayoutManager(this, 2)
            binding.rvOthers.adapter = AppAdapter(this, list, true)


            category = categorizeMenus(response.result.menus)
            Log.d("data", categorizeMenus(response.result.menus).toString())
            println(response.result.menus)

            binding.rvApps.layoutManager = GridLayoutManager(this, 2)
            binding.rvApps.adapter = AppAdapter(this, category["APPS"]!!)

            val gridLayoutManager = GridLayoutManager(this, 2)

            gridLayoutManager.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
                override fun getSpanSize(position: Int): Int {
                    val totalItems = category["HELP & MORE"]?.size ?: 0

                    return if (position >= totalItems - 2) {
                        2 // full width (linear)
                    } else {
                        1 // grid item
                    }
                }
            }

            binding.rvHelpMore.layoutManager = gridLayoutManager
            binding.rvHelpMore.adapter =
                AppAdapter(this, category["HELP & MORE"] ?: emptyList(), true, true)
        }

        viewModel.error.observe(this) { errorMessage ->
            // Handle error
            Toast.makeText(this, errorMessage, errorMessage.length).show()
        }
    }
    fun categorizeMenus(menus: List<MenuItem>): Map<String, List<MenuItem>> {
        val categories = mutableMapOf<String, MutableList<MenuItem>>()
        var currentCategory = ""

        menus.forEach { menu ->
            when (menu.type) {
                0 -> {
                    // Header/Category
                    currentCategory = menu.label
                    categories[currentCategory] = mutableListOf()
                }
                1 -> {
                    // Menu Item
                    if (currentCategory.isNotEmpty()) {
                        categories[currentCategory]?.add(menu)
                    }
                }
            }
        }

        return categories
    }

}