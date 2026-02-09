package ru.otus.cryptosample.coins.feature.adapter

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import coil.load
import ru.otus.cryptosample.R
import ru.otus.cryptosample.coins.feature.CoinState
import ru.otus.cryptosample.databinding.ItemCoinBinding

class CoinViewHolder(
    private val binding: ItemCoinBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(coin: CoinState, innerRecyclerView: Boolean = false) {
        with(binding) {
            itemView.layoutParams.width =
                if (innerRecyclerView) COIN_VIEW_WIDTH else ViewGroup.LayoutParams.MATCH_PARENT
            coinName.text = coin.name
            coinPrice.text = coin.price
            coinChange.text = coin.discount

            val changeColor = if (coin.goesUp) {
                ContextCompat.getColor(itemView.context, android.R.color.holo_red_dark)
            } else {
                ContextCompat.getColor(itemView.context, android.R.color.holo_green_dark)
            }
            coinChange.setTextColor(changeColor)

            coinIcon.load(coin.image) {
                placeholder(R.drawable.generic)
                error(R.drawable.generic)
            }

            fireBadge.isVisible = coin.highlight
        }
    }

    fun bindFireBadge(highlight: Boolean) {
        with(binding.fireBadge) {
            animate().cancel()
            if (highlight) {
                animate().alpha(1f)
                    .setListener(object : AnimatorListenerAdapter() {
                        override fun onAnimationStart(animation: Animator) {
                            visibility = View.VISIBLE
                        }

                        override fun onAnimationEnd(animation: Animator) {
                            alpha = 1f
                        }
                    })
            } else {
                animate().alpha(0f).setListener(object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        visibility = View.GONE
                        alpha = 0f
                    }
                })
            }
        }
    }

    companion object {
        const val COIN_VIEW_WIDTH = 300
    }
}
