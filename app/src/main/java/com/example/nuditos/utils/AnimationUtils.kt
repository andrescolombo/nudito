package com.example.nuditos.utils

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.view.View
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.OvershootInterpolator

/**
 * Utilidades para animaciones en la aplicación
 */
object AnimationUtils {
    
    /**
     * Anima la aparición de una vista con efecto de escala
     */
    fun scaleIn(view: View, duration: Long = 300) {
        view.scaleX = 0f
        view.scaleY = 0f
        view.visibility = View.VISIBLE
        
        view.animate()
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(duration)
            .setInterpolator(OvershootInterpolator())
            .start()
    }
    
    /**
     * Anima la desaparición de una vista con efecto de escala
     */
    fun scaleOut(view: View, duration: Long = 200, onComplete: (() -> Unit)? = null) {
        view.animate()
            .scaleX(0f)
            .scaleY(0f)
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .setListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    view.visibility = View.GONE
                    view.scaleX = 1f
                    view.scaleY = 1f
                    onComplete?.invoke()
                }
            })
            .start()
    }
    
    /**
     * Anima un pulso en una vista
     */
    fun pulse(view: View, scale: Float = 1.1f, duration: Long = 150) {
        val scaleX = ObjectAnimator.ofFloat(view, "scaleX", 1f, scale, 1f)
        val scaleY = ObjectAnimator.ofFloat(view, "scaleY", 1f, scale, 1f)
        
        scaleX.duration = duration
        scaleY.duration = duration
        
        scaleX.start()
        scaleY.start()
    }
    
    /**
     * Anima el deslizamiento hacia arriba de una vista
     */
    fun slideUp(view: View, duration: Long = 300) {
        view.translationY = view.height.toFloat()
        view.visibility = View.VISIBLE
        
        view.animate()
            .translationY(0f)
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .start()
    }
    
    /**
     * Anima el deslizamiento hacia abajo de una vista
     */
    fun slideDown(view: View, duration: Long = 200, onComplete: (() -> Unit)? = null) {
        view.animate()
            .translationY(view.height.toFloat())
            .setDuration(duration)
            .setInterpolator(AccelerateDecelerateInterpolator())
            .setListener(object : AnimatorListenerAdapter() {
                override fun onAnimationEnd(animation: Animator) {
                    view.visibility = View.GONE
                    view.translationY = 0f
                    onComplete?.invoke()
                }
            })
            .start()
    }
}
