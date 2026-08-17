package com.example.studiatvv

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.KeyEvent
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity

abstract class BaseActivity : FragmentActivity() {
    private var lastRightPressTime = 0L
    private var lastLeftPressTime = 0L
    private val actionHandler = Handler(Looper.getMainLooper())
    private var pendingSingleClickRight: Runnable? = null
    private var pendingSingleClickLeft: Runnable? = null

    private val autoPlayHandler = Handler(Looper.getMainLooper())
    private var autoPlayRunnable: Runnable? = null

    open val leftActivity: Class<*>? = null
    open val rightActivity: Class<*>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val isForward = intent.getBooleanExtra("AUTO_PLAY_FORWARD", false)
        val isReverse = intent.getBooleanExtra("AUTO_PLAY_REVERSE", false)

        if (isForward) {
            autoPlayRunnable = Runnable {
                if (rightActivity != null) {
                    goToRight(true, false)
                } else {
                    // Si llega al final (ContactoActivity), regresa a la Main automáticamente
                    goToMainActivity()
                }
            }
            autoPlayHandler.postDelayed(autoPlayRunnable!!, 5000L)
        } else if (isReverse) {
            autoPlayRunnable = Runnable {
                if (leftActivity != null) {
                    goToLeft(false, true)
                } else {
                    stopAutoPlay()
                }
            }
            autoPlayHandler.postDelayed(autoPlayRunnable!!, 5000L)
        }
    }

    protected fun animateEntrance() {
        val rootLayout = (findViewById<View>(android.R.id.content) as? ViewGroup)?.getChildAt(0) as? ViewGroup
        rootLayout?.let { parent ->
            for (i in 0 until parent.childCount) {
                val view = parent.getChildAt(i)
                view.alpha = 0f
                view.translationY = 150f
                view.animate().alpha(1f).translationY(0f).setDuration(800).setStartDelay(i * 120L).start()
            }
        }
    }

    private fun goToRight(autoPlayForward: Boolean, autoPlayReverse: Boolean) {
        rightActivity?.let {
            val intent = Intent(this, it)
            intent.putExtra("AUTO_PLAY_FORWARD", autoPlayForward)
            intent.putExtra("AUTO_PLAY_REVERSE", autoPlayReverse)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            finish()
        }
    }

    private fun goToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("AUTO_PLAY_FORWARD", true)
        startActivity(intent)
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        finish()
    }

    private fun goToLeft(autoPlayForward: Boolean, autoPlayReverse: Boolean) {
        leftActivity?.let {
            val intent = Intent(this, it)
            intent.putExtra("AUTO_PLAY_FORWARD", autoPlayForward)
            intent.putExtra("AUTO_PLAY_REVERSE", autoPlayReverse)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
            finish()
        }
    }

    private fun stopAutoPlay() {
        autoPlayRunnable?.let { autoPlayHandler.removeCallbacks(it) }
        autoPlayRunnable = null
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        // Botón de enmedio del control para cancelar cualquier autoplay activo
        if (keyCode == KeyEvent.KEYCODE_DPAD_CENTER || keyCode == KeyEvent.KEYCODE_ENTER) {
            stopAutoPlay()
            return true
        }

        // Cualquier toque manual en las flechas detiene el autoplay actual
        stopAutoPlay()

        when (keyCode) {
            KeyEvent.KEYCODE_DPAD_RIGHT -> {
                pendingSingleClickLeft?.let { actionHandler.removeCallbacks(it) }

                val currentTime = System.currentTimeMillis()
                if (currentTime - lastRightPressTime < 400) {
                    pendingSingleClickRight?.let { actionHandler.removeCallbacks(it) }
                    pendingSingleClickRight = null

                    autoPlayRunnable = Runnable {
                        if (rightActivity != null) {
                            goToRight(true, false)
                        } else {
                            goToMainActivity()
                        }
                    }
                    autoPlayHandler.postDelayed(autoPlayRunnable!!, 5000L)
                    return true
                }

                lastRightPressTime = currentTime

                pendingSingleClickRight?.let { actionHandler.removeCallbacks(it) }
                pendingSingleClickRight = Runnable {
                    if (rightActivity != null) {
                        goToRight(false, false)
                    }
                }
                actionHandler.postDelayed(pendingSingleClickRight!!, 400L)
                return true
            }
            KeyEvent.KEYCODE_DPAD_LEFT -> {
                pendingSingleClickRight?.let { actionHandler.removeCallbacks(it) }

                val currentTime = System.currentTimeMillis()
                if (currentTime - lastLeftPressTime < 400) {
                    pendingSingleClickLeft?.let { actionHandler.removeCallbacks(it) }
                    pendingSingleClickLeft = null

                    autoPlayRunnable = Runnable {
                        if (leftActivity != null) {
                            goToLeft(false, true)
                        } else {
                            stopAutoPlay()
                        }
                    }
                    autoPlayHandler.postDelayed(autoPlayRunnable!!, 5000L)
                    return true
                }

                lastLeftPressTime = currentTime

                pendingSingleClickLeft?.let { actionHandler.removeCallbacks(it) }
                pendingSingleClickLeft = Runnable {
                    if (leftActivity != null) {
                        goToLeft(false, false)
                    }
                }
                actionHandler.postDelayed(pendingSingleClickLeft!!, 400L)
                return true
            }
        }
        return super.onKeyDown(keyCode, event)
    }

    override fun onDestroy() {
        super.onDestroy()
        stopAutoPlay()
        pendingSingleClickRight?.let { actionHandler.removeCallbacks(it) }
        pendingSingleClickLeft?.let { actionHandler.removeCallbacks(it) }
    }
}