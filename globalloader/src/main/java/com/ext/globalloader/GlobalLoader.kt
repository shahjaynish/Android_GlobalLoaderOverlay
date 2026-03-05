package com.ext.globalloader

import android.app.Activity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout

object GlobalLoader {

    private var loaderView: FrameLayout? = null

    fun show(activity: Activity) {
        if (loaderView != null) return

        val rootView = activity.findViewById<ViewGroup>(android.R.id.content)

        loaderView = LayoutInflater.from(activity)
            .inflate(R.layout.loader_overlay, rootView, false) as FrameLayout

        rootView.addView(loaderView)
    }

    fun hide() {
        loaderView?.let {
            val parent = it.parent as? ViewGroup
            parent?.removeView(it)
        }
        loaderView = null
    }
}