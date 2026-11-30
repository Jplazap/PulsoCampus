package com.example.noticias_vdrssemanal_revista.ui

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.noticias_vdrssemanal_revista.R

object NavigationHelper {

    enum class Tab {
        NOTICIAS,
        REVISTAS,
        VIDEOS
    }

    fun setupBottomNavigation(
        activity: Activity,
        currentTab: Tab,
        onTabSelected: ((Tab) -> Unit)? = null
    ) {
        val root = activity.findViewById<View>(R.id.bottomNavContainer) ?: return

        val itemNoticias = root.findViewById<View>(R.id.navItemNoticias)
        val itemRevistas = root.findViewById<View>(R.id.navItemRevistas)
        val itemVideos = root.findViewById<View>(R.id.navItemVideos)

        val pillNoticias = root.findViewById<LinearLayout>(R.id.navPillNoticias)
        val pillRevistas = root.findViewById<LinearLayout>(R.id.navPillRevistas)
        val pillVideos = root.findViewById<LinearLayout>(R.id.navPillVideos)

        val iconNoticias = root.findViewById<ImageView>(R.id.navIconNoticias)
        val iconRevistas = root.findViewById<ImageView>(R.id.navIconRevistas)
        val iconVideos = root.findViewById<ImageView>(R.id.navIconVideos)

        val textNoticias = root.findViewById<TextView>(R.id.navTextNoticias)
        val textRevistas = root.findViewById<TextView>(R.id.navTextRevistas)
        val textVideos = root.findViewById<TextView>(R.id.navTextVideos)

        val colorActive = ContextCompat.getColor(activity, R.color.petrol_primary)
        val colorInactive = ContextCompat.getColor(activity, R.color.nav_inactive)

        fun updateItemUI(
            tab: Tab,
            pill: LinearLayout?,
            icon: ImageView?,
            text: TextView?
        ) {
            val isActive = tab == currentTab
            if (isActive) {
                pill?.setBackgroundResource(R.drawable.bg_nav_active_indicator)
                icon?.setColorFilter(colorActive)
                text?.setTextColor(colorActive)
                text?.setTypeface(null, Typeface.BOLD)
            } else {
                pill?.background = null
                icon?.setColorFilter(colorInactive)
                text?.setTextColor(colorInactive)
                text?.setTypeface(null, Typeface.NORMAL)
            }
        }

        updateItemUI(Tab.NOTICIAS, pillNoticias, iconNoticias, textNoticias)
        updateItemUI(Tab.REVISTAS, pillRevistas, iconRevistas, textRevistas)
        updateItemUI(Tab.VIDEOS, pillVideos, iconVideos, textVideos)

        itemNoticias?.setOnClickListener {
            if (onTabSelected != null) {
                onTabSelected(Tab.NOTICIAS)
            } else if (currentTab != Tab.NOTICIAS) {
                val intent = Intent(activity, NoticiasActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                }
                activity.startActivity(intent)
            }
        }

        itemRevistas?.setOnClickListener {
            if (onTabSelected != null) {
                onTabSelected(Tab.REVISTAS)
            } else if (currentTab != Tab.REVISTAS) {
                val intent = Intent(activity, RevistasActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                }
                activity.startActivity(intent)
            }
        }

        itemVideos?.setOnClickListener {
            if (onTabSelected != null) {
                onTabSelected(Tab.VIDEOS)
            } else if (currentTab != Tab.VIDEOS) {
                val intent = Intent(activity, ResumenActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                }
                activity.startActivity(intent)
            }
        }
    }
}
