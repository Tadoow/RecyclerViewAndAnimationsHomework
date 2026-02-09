package ru.otus.cryptosample.coins.feature.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.otus.cryptosample.R
import ru.otus.cryptosample.coins.feature.innerAdapter.CoinInnerListViewHolder
import ru.otus.cryptosample.coins.feature.innerAdapter.CoinsInnerAdapter
import ru.otus.cryptosample.databinding.ItemCategoryHeaderBinding
import ru.otus.cryptosample.databinding.ItemCoinBinding
import ru.otus.cryptosample.databinding.ItemCoinInnerListBinding

class CoinsAdapter(private val sharedViewPool: RecyclerView.RecycledViewPool) :
    ListAdapter<CoinsAdapterItem, RecyclerView.ViewHolder>(DIFF_CALLBACK) {

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is CoinsAdapterItem.CategoryHeader -> R.layout.item_category_header
            is CoinsAdapterItem.CoinItem -> R.layout.item_coin
            is CoinsAdapterItem.CoinInnerList -> R.layout.item_coin_inner_list
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            R.layout.item_category_header -> CategoryHeaderViewHolder(
                ItemCategoryHeaderBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )

            R.layout.item_coin -> CoinViewHolder(
                ItemCoinBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )

            R.layout.item_coin_inner_list -> {
                val innerAdapter = CoinsInnerAdapter()
                val innerLayout =
                    LinearLayoutManager(parent.context, LinearLayoutManager.HORIZONTAL, false)
                val binding =
                    ItemCoinInnerListBinding.inflate(
                        LayoutInflater.from(parent.context),
                        parent,
                        false
                    )

                innerLayout.recycleChildrenOnDetach = true
                innerLayout.initialPrefetchItemCount = 4
                binding.innerRecyclerView.apply {
                    adapter = innerAdapter
                    layoutManager = innerLayout
                    itemAnimator = null
                    setItemViewCacheSize(4)
                    setHasFixedSize(true)
                    setRecycledViewPool(sharedViewPool)
                }
                CoinInnerListViewHolder(binding)
            }

            else -> throw IllegalArgumentException("Unknown view type: $viewType")
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int,
        payloads: List<Any?>
    ) {
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads)
        } else {
            when (holder) {
                is CoinViewHolder -> (payloads[0] as? Boolean)?.let(holder::bindFireBadge)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is CoinsAdapterItem.CategoryHeader -> {
                (holder as? CategoryHeaderViewHolder)?.bind(item.categoryName)
            }

            is CoinsAdapterItem.CoinItem -> {
                (holder as? CoinViewHolder)?.bind(item.coin)
            }

            is CoinsAdapterItem.CoinInnerList -> {
                (holder as? CoinInnerListViewHolder)?.bind(item.coins)
            }
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<CoinsAdapterItem>() {
            override fun areItemsTheSame(
                oldItem: CoinsAdapterItem,
                newItem: CoinsAdapterItem
            ): Boolean {
                return when (oldItem) {
                    is CoinsAdapterItem.CategoryHeader if newItem is CoinsAdapterItem.CategoryHeader -> oldItem.categoryId == newItem.categoryId
                    is CoinsAdapterItem.CoinItem if newItem is CoinsAdapterItem.CoinItem -> oldItem.coin.id == newItem.coin.id
                    is CoinsAdapterItem.CoinInnerList if newItem is CoinsAdapterItem.CoinInnerList -> oldItem.categoryId == newItem.categoryId
                    else -> oldItem == newItem
                }
            }

            override fun areContentsTheSame(
                oldItem: CoinsAdapterItem,
                newItem: CoinsAdapterItem
            ): Boolean {
                return when (oldItem) {
                    is CoinsAdapterItem.CategoryHeader if newItem is CoinsAdapterItem.CategoryHeader -> oldItem.categoryName == newItem.categoryName
                    is CoinsAdapterItem.CoinItem if newItem is CoinsAdapterItem.CoinItem -> oldItem.coin == newItem.coin
                    is CoinsAdapterItem.CoinInnerList if newItem is CoinsAdapterItem.CoinInnerList -> oldItem.coins == newItem.coins
                    else -> oldItem == newItem
                }
            }

            override fun getChangePayload(
                oldItem: CoinsAdapterItem,
                newItem: CoinsAdapterItem
            ): Any? {
                return when {
                    oldItem is CoinsAdapterItem.CoinItem && newItem is CoinsAdapterItem.CoinItem && oldItem.coin.highlight != newItem.coin.highlight -> newItem.coin.highlight
                    else -> super.getChangePayload(oldItem, newItem)
                }
            }

        }
    }
}
