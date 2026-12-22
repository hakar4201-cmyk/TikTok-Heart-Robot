package com.tiktok.heartrobot

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(20, 20, 30))

        val title = TextView(this)
        title.text = "TikTok Heart Robot ❤️"
        title.textSize = 25f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val count = TextView(this)
        count.text = "0 Likes"
        count.textSize = 30f
        count.setTextColor(Color.WHITE)

        val start = Button(this)
        start.text = "START ❤️"

        val stop = Button(this)
        stop.text = "STOP ⏹"

        layout.addView(title)
        layout.addView(count)
        layout.addView(start)
        layout.addView(stop)

        setContentView(layout)
    }
}
