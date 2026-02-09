package ru.otus.cryptosample.coins.feature.adapter

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.view.animation.AccelerateInterpolator
import android.view.animation.DecelerateInterpolator
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.RecyclerView

class CoinsItemAnimator : DefaultItemAnimator() {

    init {
        supportsChangeAnimations = false
    }

    override fun animateAdd(holder: RecyclerView.ViewHolder): Boolean {
        with(holder.itemView) {
            animate().cancel()
            translationY = -holder.itemView.height.toFloat()
            alpha = 0f
            animate().apply {
                translationY(0f)
                alpha(1f)
                startDelay = 150
                duration = 350
                interpolator = DecelerateInterpolator()
                setListener(object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        translationY = 0f
                        alpha = 1f
                        dispatchAddFinished(holder)
                    }
                })
            }
        }

        return true
    }

    override fun animateRemove(holder: RecyclerView.ViewHolder): Boolean {
        with(holder.itemView) {
            animate().cancel()
            animate().apply {
                translationX(width.toFloat())
                alpha(0f)
                startDelay = 0
                duration = 300
                interpolator = AccelerateInterpolator()
                setListener(object : AnimatorListenerAdapter() {
                    override fun onAnimationEnd(animation: Animator) {
                        translationX = 0f
                        alpha = 1f
                        dispatchRemoveFinished(holder)
                    }
                })
            }
        }

        return true
    }

}
