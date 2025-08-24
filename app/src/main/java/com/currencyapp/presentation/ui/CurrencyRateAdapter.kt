package com.currencyapp.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.currencyapp.databinding.ItemCurrencyRateBinding

class CurrencyDiffCallback : DiffUtil.ItemCallback<Pair<String, Double>>() {
    override fun areItemsTheSame(
        oldItem: Pair<String, Double>,
        newItem: Pair<String, Double>
    ): Boolean {
        return oldItem.first == newItem.first
    }

    override fun areContentsTheSame(
        oldItem: Pair<String, Double>,
        newItem: Pair<String, Double>
    ): Boolean {
        return oldItem == newItem
    }

    override fun getChangePayload(
        oldItem: Pair<String, Double>,
        newItem: Pair<String, Double>
    ): Any? {
        val bundle = Bundle()

        if (oldItem.second != newItem.second) {
            bundle.putDouble("KEY_VALUE", newItem.second)
        }

        return if (bundle.isEmpty) null else bundle
    }
}

class CurrencyRateAdapter :
    ListAdapter<Pair<String, Double>, CurrencyRateAdapter.CurrencyViewHolder>(
        CurrencyDiffCallback()
    ) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CurrencyViewHolder {
        return CurrencyViewHolder(
            ItemCurrencyRateBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: CurrencyViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    override fun onBindViewHolder(
        holder: CurrencyViewHolder,
        position: Int,
        payloads: MutableList<Any>
    ) {
        if (payloads.isNotEmpty()) {
            val bundle = payloads[0] as Bundle
            holder.binding.tvCurrencyRate.text =
                String.format("%.2f", bundle.getDouble("KEY_VALUE", 0.0))
        } else {
            super.onBindViewHolder(holder, position, payloads)
        }
    }

    inner class CurrencyViewHolder(val binding: ItemCurrencyRateBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Pair<String, Double>) {
            binding.tvCurrencyCode.text = item.first
            binding.tvCurrencyRate.text = String.format("%.2f", item.second)
        }
    }
}

data class User(
    val id: String,
    val name: String,
    val avatarUrl: String,
    val status: String // e.g. "online", "offline", "away"
)

class ProfileDiffCallback : DiffUtil.ItemCallback<User>() {
    override fun areItemsTheSame(
        oldItem: User,
        newItem: User
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: User,
        newItem: User
    ): Boolean {
        return oldItem == newItem
    }

    override fun getChangePayload(oldItem: User, newItem: User): Any? {
        val bundle = Bundle()

        if (oldItem.name != newItem.name) {
            bundle.putString("KEY_NAME", newItem.name)
        }
        if (oldItem.avatarUrl != newItem.avatarUrl) {
            bundle.putString("KEY_URL", newItem.avatarUrl)
        }
        if (oldItem.status != newItem.status) {
            bundle.putString("KEY_STATUs", newItem.status)
        }

        return if (bundle.isEmpty) null else bundle
    }
}

