package com.chieflauncher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(13, 15, 20)
    private val panel = Color.rgb(29, 33, 43)
    private val red = Color.rgb(255, 48, 54)
    private val white = Color.WHITE
    private val muted = Color.rgb(174, 181, 194)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 32)
        }
        scroll.addView(root)

        val logo = ImageView(this).apply {
            setImageResource(com.chieflauncher.R.mipmap.chief_icon)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }
        root.addView(logo, LinearLayout.LayoutParams(76, 76))
        addText(root, "CHIEF LAUNCHER", 28f, white, true, 18)
        addText(root, "ANDROID • MINECRAFT JAVA", 12f, red, true, 4)
        addText(root, "Your custom launcher dashboard", 14f, muted, false, 20)

        section(root, "GAME PROFILE")
        card(root, "Minecraft Java", "Target version: 1.21.11  •  Fabric")
        card(root, "Launcher engine", "Not connected yet. A compatible Java launcher engine must be integrated before Play can launch the game.")
        val play = Button(this).apply {
            text = "PLAY  •  ENGINE NOT INSTALLED"
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(red)
            isEnabled = false
        }
        root.addView(play, matchWrap())

        section(root, "MOBILE CONTROLS")
        card(root, "Bedrock-style touch HUD", "Planned controls: joystick, jump, attack, mine, interact, inventory, camera, sneak, sprint, offhand, drop, perspective, emotes and quick chat.")
        section(root, "MODS")
        card(root, "Simple Voice Chat", "Compatibility setup required on Android. A server with the mod is also required.")
        card(root, "Flashback", "Replay support and mobile touch layout require version and device compatibility testing.")
        section(root, "PERFORMANCE")
        addText(root, "Render distance: experimental setting", 14f, white, true, 6)
        val distance = SeekBar(this).apply { max = 126; progress = 14 }
        root.addView(distance, matchWrap())
        val distanceLabel = addText(root, "16 chunks", 13f, red, true, 10)
        distance.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                distanceLabel.text = "${progress + 2} chunks"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
        addText(root, "128 chunks is experimental and may cause severe lag, overheating or crashes. No performance guarantee.", 12f, muted, false, 18)

        section(root, "SKIN SETTINGS")
        card(root, "Skin manager", "Import PNG skin • Classic / Slim model • Preview and saved skins (game integration pending)")
        section(root, "LANGUAGE")
        card(root, "English", "English is the only available launcher language.")
        section(root, "ABOUT")
        addText(root, "Chief Launcher prototype 0.1.0\nThis is the starter interface, not a complete Minecraft launcher. No game files, Microsoft sign-in, Java runtime or mod installer are included yet.", 12f, muted, false, 0)

        setContentView(scroll)
    }

    private fun section(root: LinearLayout, title: String) {
        addText(root, title, 13f, red, true, 10)
    }

    private fun card(root: LinearLayout, title: String, body: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 14, 16, 14)
            setBackgroundColor(panel)
        }
        addText(box, title, 16f, white, true, 6)
        addText(box, body, 12f, muted, false, 0)
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.bottomMargin = 10
        root.addView(box, lp)
    }

    private fun addText(root: LinearLayout, value: String, size: Float, color: Int, bold: Boolean, bottom: Int): TextView {
        val t = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
            setPadding(0, 0, 0, bottom)
        }
        root.addView(t, matchWrap())
        return t
    }

    private fun matchWrap() = LinearLayout.LayoutParams(-1, -2)
}
