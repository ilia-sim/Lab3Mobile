package ru.simonov.lab3_mobile

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val titleRes = intent.getIntExtra("TITLE_RES", 0)
        val imageRes = intent.getIntExtra("IMAGE_RES", 0)
        val descRes = intent.getIntExtra("DESC_RES", 0)
        val fullDescRes = intent.getIntExtra("FULL_DESC_RES", 0)
        val dayNumber = intent.getIntExtra("DAY_NUMBER", 1)

        findViewById<TextView>(R.id.textDay).text = getString(R.string.dayText, dayNumber)
        findViewById<TextView>(R.id.textTitle).setText(titleRes)
        findViewById<ImageView>(R.id.image).setImageResource(imageRes)
        findViewById<TextView>(R.id.desc).setText(descRes)
        findViewById<TextView>(R.id.fullDesc).setText(fullDescRes)
    }
}