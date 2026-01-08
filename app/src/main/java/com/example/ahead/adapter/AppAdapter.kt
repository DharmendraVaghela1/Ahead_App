package com.example.ahead.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ahead.databinding.AppItemBinding
import com.example.ahead.databinding.LastAppItemBinding
import com.example.ahead.databinding.SecondAppItemBinding
import com.example.ahead.model.MenuItem

class AppAdapter(
    var context: Context,
    var items: List<MenuItem>,
    var isClicked: Boolean = false,
    var wantToAlterLastTwo: Boolean = false
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    companion object {
        private const val TYPE_NORMAL = 0
        private const val TYPE_SECOND_LAST = 1
        private const val TYPE_LAST = 2
    }

    class NormalViewHolder(var binding: AppItemBinding) : RecyclerView.ViewHolder(binding.root)
    class SecondLastViewHolder(var binding: SecondAppItemBinding) : RecyclerView.ViewHolder(binding.root)
    class LastViewHolder(var binding: LastAppItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun getItemViewType(position: Int): Int {
        if (!wantToAlterLastTwo) return TYPE_NORMAL

        val totalItems = if (isClicked) items.size else 4

        return when {
            position == totalItems - 1 -> TYPE_LAST
            position == totalItems - 2 -> TYPE_SECOND_LAST
            else -> TYPE_NORMAL
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_SECOND_LAST -> SecondLastViewHolder(
                SecondAppItemBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
            )
            TYPE_LAST -> LastViewHolder(
                LastAppItemBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
            )
            else -> NormalViewHolder(
                AppItemBinding.inflate(
                    LayoutInflater.from(parent.context), parent, false
                )
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        when (holder) {
            is NormalViewHolder -> {
                holder.binding.txtAppName.text = item.label
                Glide.with(context)
                    .load(item.icon)
                    .into(holder.binding.imgAppIcon)
            }
            is SecondLastViewHolder -> {
                holder.binding.txtAppName.text = item.label
                Glide.with(context)
                    .load(item.icon)
                    .into(holder.binding.imgAppIcon)
            }
            is LastViewHolder -> {
                holder.binding.txtAppName.text = item.label

            }
        }
    }

    override fun getItemCount(): Int {
        return if (isClicked) {
            items.size
        } else {
            4
        }
    }
}