package ru.otus.cryptosample.coins.feature.innerAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import ru.otus.cryptosample.R
import ru.otus.cryptosample.coins.feature.CoinState
import ru.otus.cryptosample.coins.feature.adapter.CoinViewHolder
import ru.otus.cryptosample.databinding.ItemCoinBinding

class CoinsInnerAdapter : ListAdapter<CoinState, CoinViewHolder>(DIFF_CALLBACK) {

    override fun getItemViewType(position: Int): Int {
        return R.layout.item_coin
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CoinViewHolder {
        return when (viewType) {
            R.layout.item_coin -> {
                CoinViewHolder(
                    ItemCoinBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )
                )
            }

            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(holder: CoinViewHolder, position: Int, payloads: List<Any?>) {
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads)
        } else {
            (payloads[0] as? Boolean)?.let(holder::bindFireBadge)
        }
    }

    override fun onBindViewHolder(
        holder: CoinViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position), true)
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<CoinState>() {
            override fun areItemsTheSame(
                oldItem: CoinState,
                newItem: CoinState
            ): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(
                oldItem: CoinState,
                newItem: CoinState
            ): Boolean {
                return oldItem == newItem
            }

            override fun getChangePayload(oldItem: CoinState, newItem: CoinState): Any? {
                return if (oldItem.highlight != newItem.highlight) {
                    newItem.highlight
                } else {
                    super.getChangePayload(oldItem, newItem)
                }
            }
        }
    }
}
