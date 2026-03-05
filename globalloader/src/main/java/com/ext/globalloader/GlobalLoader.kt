package com.ext.globalloader

import android.app.Activity
import android.graphics.PorterDuff
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ProgressBar

object GlobalLoader {

    private var loaderView: FrameLayout? = null

    private var loaderColor: Int? = null
    private var backgroundColor: Int? = null

    fun setLoaderColor(color: Int) {
        loaderColor = color
        applyCustomization()
    }

    fun setBackgroundColor(color: Int) {
        backgroundColor = color
        applyCustomization()
    }

    fun show(activity: Activity) {
        if (loaderView != null) return

        val rootView = activity.findViewById<ViewGroup>(android.R.id.content)

        loaderView = LayoutInflater.from(activity)
            .inflate(R.layout.loader_overlay, rootView, false) as FrameLayout

        rootView.addView(loaderView)

        applyCustomization()
    }

    fun hide() {
        loaderView?.let {
            val parent = it.parent as? ViewGroup
            parent?.removeView(it)
        }
        loaderView = null
    }

    private fun applyCustomization() {

        loaderView?.let { view ->

            val progressBar = view.findViewById<ProgressBar>(R.id.loaderProgress)

            loaderColor?.let {
                progressBar.indeterminateDrawable
                    .setColorFilter(it, PorterDuff.Mode.SRC_IN)
            }

            backgroundColor?.let {
                view.setBackgroundColor(it)
            }
        }
    }
}