package com.example.myassssmentapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.myassssmentapplication.databinding.ActivityDetailsBinding
import com.example.myassssmentapplication.model.Entity
class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        
        val entity = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_ENTITY, Entity::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Entity>(EXTRA_ENTITY)
        }
        entity?.let { showDetails(it) }
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun showDetails(entity: Entity) {
        binding.tvAssetType.text = entity.assetType
        binding.tvTicker.text = entity.ticker
        binding.tvPrice.text = String.format("$%.2f", entity.currentPrice)
        binding.tvDividend.text = entity.dividendYield
        binding.tvDescription.text = entity.description
    }

    companion object {
        const val EXTRA_ENTITY = "extra_entity"
    }
}






