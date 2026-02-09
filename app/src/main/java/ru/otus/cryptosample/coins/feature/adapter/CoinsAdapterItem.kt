package ru.otus.cryptosample.coins.feature.adapter

import ru.otus.cryptosample.coins.feature.CoinState
import ru.otus.cryptosample.coins.feature.CoinsScreenState

sealed class CoinsAdapterItem {
    data class CategoryHeader(
        val categoryId: String,
        val categoryName: String
    ) : CoinsAdapterItem()

    data class CoinItem(val coin: CoinState) : CoinsAdapterItem()
    data class CoinInnerList(
        val categoryId: String,
        val coins: List<CoinState>
    ) : CoinsAdapterItem()
}

fun CoinsScreenState.toAdapterItems(): List<CoinsAdapterItem> {
    val adapterItems = mutableListOf<CoinsAdapterItem>()
    categories.forEach { category ->
        adapterItems.add(
            CoinsAdapterItem.CategoryHeader(
                categoryId = category.id,
                categoryName = category.name
            )
        )

        if (category.coins.size > 10) {
            adapterItems.add(
                CoinsAdapterItem.CoinInnerList(
                    categoryId = category.id,
                    coins = category.coins,
                )
            )
        } else {
            category.coins.forEach { coin ->
                adapterItems.add(CoinsAdapterItem.CoinItem(coin))
            }
        }
    }
    return adapterItems
}
