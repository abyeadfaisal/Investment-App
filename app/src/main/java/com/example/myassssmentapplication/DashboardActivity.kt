package com.example.myassssmentapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myassssmentapplication.databinding.ActivityDashboardBinding
import com.example.myassssmentapplication.model.Entity
import com.example.myassssmentapplication.ui.EntityAdapter
import com.example.myassssmentapplication.viewmodel.DashboardViewModel

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupRecycler()
        observeViewModel()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(false)
    }

    private fun setupRecycler() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun observeViewModel() {
        viewModel.entities.observe(this, Observer { entities ->
            val adapter = EntityAdapter(entities) { entity ->
                val intent = Intent(this, DetailsActivity::class.java)
                intent.putExtra(DetailsActivity.EXTRA_ENTITY, entity)
                startActivity(intent)
            }
            binding.recyclerView.adapter = adapter
        })

        viewModel.isLoading.observe(this, Observer { _ ->
            // Handle loading state if needed
        })
    }
}






