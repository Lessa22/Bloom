package com.example.bloom.ui.journal

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bloom.R
import com.example.bloom.data.local.entity.Discovery
import com.example.bloom.databinding.ItemDiscoveryBinding
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class DiscoveryAdapter(
    private val onItemClick: (Discovery) -> Unit
) : ListAdapter<Discovery, DiscoveryAdapter.DiscoveryViewHolder>(DiscoveryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiscoveryViewHolder {
        val binding = ItemDiscoveryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DiscoveryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DiscoveryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class DiscoveryViewHolder(
        private val binding: ItemDiscoveryBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(discovery: Discovery) {
            binding.textName.text = discovery.name
            binding.textTimestamp.text = formatDate(discovery.timestamp)

            // Charger l'image avec Glide
            val imageFile = File(discovery.imagePath)
            if (imageFile.exists()) {
                Glide.with(binding.root.context)
                    .load(imageFile)
                    .centerCrop()
                    .placeholder(R.drawable.ic_image)
                    .into(binding.imagePreview)
            } else {
                binding.imagePreview.setImageResource(R.drawable.ic_image)
            }
        }

        private fun formatDate(timestamp: Long): String {
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            return sdf.format(Date(timestamp))
        }
    }

    class DiscoveryDiffCallback : DiffUtil.ItemCallback<Discovery>() {
        override fun areItemsTheSame(oldItem: Discovery, newItem: Discovery): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Discovery, newItem: Discovery): Boolean {
            return oldItem == newItem
        }
    }
}