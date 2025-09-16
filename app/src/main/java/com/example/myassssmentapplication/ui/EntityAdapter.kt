package com.example.myassssmentapplication.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myassssmentapplication.databinding.ItemEntityBinding
import com.example.myassssmentapplication.model.Entity

class EntityAdapter(
    private val items: List<Entity>,
    private val onClick: (Entity) -> Unit
) : RecyclerView.Adapter<EntityAdapter.EntityViewHolder>() {

    inner class EntityViewHolder(val binding: ItemEntityBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Entity) {
            binding.tvAssetType.text = item.assetType
            binding.tvTicker.text = item.ticker
            binding.tvPrice.text = String.format("$%.2f", item.currentPrice)
            binding.tvDividend.text = item.dividendYield
            binding.root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntityViewHolder {
        val binding = ItemEntityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EntityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EntityViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}






