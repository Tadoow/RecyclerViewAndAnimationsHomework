package ru.otus.cryptosample.coins.feature.innerAdapter

import androidx.recyclerview.widget.RecyclerView
import ru.otus.cryptosample.coins.feature.CoinState
import ru.otus.cryptosample.databinding.ItemCoinInnerListBinding

class CoinInnerListViewHolder(
    private val binding: ItemCoinInnerListBinding,
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(data: List<CoinState>) {
        (binding.innerRecyclerView.adapter as? CoinsInnerAdapter)?.submitList(data)
    }
}
