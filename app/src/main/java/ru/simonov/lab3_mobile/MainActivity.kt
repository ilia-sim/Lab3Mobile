package ru.simonov.lab3_mobile

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tipsList = List<Tip>(30) {index -> genTip(index + 1)}
        val recyclerView = findViewById<RecyclerView>(R.id.recView)
        val adapter = TipsAdapter(tipsList) {
            selectedTip ->
            openDetailActivity(selectedTip)
        }
        recyclerView.adapter = adapter


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun genTip(index: Int): Tip{
        val titleRes = resources.getIdentifier("tip${index}_title", "string", packageName)
        val descRes = resources.getIdentifier("tip${index}_desc", "string", packageName)
        val imageRes = resources.getIdentifier("tip${index}_img", "drawable", packageName)
        val fullDescRes = resources.getIdentifier("tip${index}_full_desc", "string", packageName)

        return Tip(
            dayNumber = index,
            titleRes = titleRes,
            descRes = descRes,
            imgRes = imageRes,
            fullDescRes = fullDescRes
        )
    }

    private fun openDetailActivity(tip: Tip) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("TITLE_RES", tip.titleRes)
            putExtra("IMAGE_RES", tip.imgRes)
            putExtra("DESC_RES", tip.descRes)
            putExtra("FULL_DESC_RES", tip.fullDescRes)
            putExtra("DAY_NUMBER", tip.dayNumber)
        }
        startActivity(intent)
    }
}