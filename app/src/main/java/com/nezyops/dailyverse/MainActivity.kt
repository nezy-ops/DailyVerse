package com.nezyops.dailyverse

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

class MainActivity : AppCompatActivity() {

    private lateinit var verseText: TextView
    private lateinit var refText: TextView
    private lateinit var dateText: TextView
    private lateinit var readText: TextView
    private lateinit var copyBtn: Button
    private lateinit var amenBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        verseText = findViewById(R.id.verseText)
        refText = findViewById(R.id.refText)
        dateText = findViewById(R.id.dateText)
        readText = findViewById(R.id.readText)
        copyBtn = findViewById(R.id.copyBtn)
        amenBtn = findViewById(R.id.amenBtn)

        loadVerse()

        copyBtn.setOnClickListener {
            val verse = VerseProvider.verseForToday()
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("verse", "\"${verse.text}\" - ${verse.reference}"))
            Toast.makeText(this, getString(R.string.verse_copied), Toast.LENGTH_SHORT).show()
        }

        amenBtn.setOnClickListener {
            val prefs = getSharedPreferences("dailyverse", Context.MODE_PRIVATE)
            val key = VerseProvider.todayKey()
            val read = prefs.getStringSet("read", mutableSetOf()) ?: mutableSetOf()
            val copy = read.toMutableSet()
            if (copy.contains(key)) copy.remove(key) else copy.add(key)
            prefs.edit().putStringSet("read", copy).apply()
            loadVerse()
        }
    }

    private fun loadVerse() {
        val verse = VerseProvider.verseForToday()
        verseText.text = "\"${verse.text}\""
        refText.text = verse.reference
        val fmt = SimpleDateFormat("EEEE, d MMMM yyyy", Locale.ENGLISH)
        fmt.timeZone = TimeZone.getTimeZone("Africa/Johannesburg")
        dateText.text = fmt.format(Calendar.getInstance(TimeZone.getTimeZone("Africa/Johannesburg")).time)

        val prefs = getSharedPreferences("dailyverse", Context.MODE_PRIVATE)
        val read = prefs.getStringSet("read", emptySet()) ?: emptySet()
        val key = VerseProvider.todayKey()
        val isRead = read.contains(key)
        amenBtn.text = if (isRead) getString(R.string.amen_done) else getString(R.string.amen)
        readText.text = getString(R.string.read_count, read.size)
    }
}
