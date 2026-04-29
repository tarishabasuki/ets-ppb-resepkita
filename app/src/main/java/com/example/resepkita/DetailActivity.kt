package com.example.resepkita

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        toolbar.setNavigationOnClickListener {
            finish()
        }

        val name = intent.getStringExtra("recipe")
        val ingredients = intent.getStringExtra("ingredients")
        val steps = intent.getStringExtra("steps")
        val image = intent.getIntExtra("image", 0)

        findViewById<TextView>(R.id.detailName).text = name
        findViewById<TextView>(R.id.detailIngredients).text = ingredients
        findViewById<TextView>(R.id.detailSteps).text = steps
        findViewById<ImageView>(R.id.detailImage).setImageResource(image)
    }


}