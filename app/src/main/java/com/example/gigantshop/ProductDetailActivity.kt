package com.example.yourapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gigantshop.R
import com.example.gigantshop.databinding.ActivityProductDetailBinding

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding

    private var isFavorite = false
    private var selectedSizeView: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClicks()
        disableSize40()
    }

    private fun setupClicks() {


        binding.backBtn.setOnClickListener {
            finish()
        }


        binding.favoriteBtn.setOnClickListener {
            isFavorite = !isFavorite

            if (isFavorite) {
                binding.favoriteBtn.setImageResource(R.drawable.img_3)
                Toast.makeText(this, "Sevimlilarga qo‘shildi ❤️", Toast.LENGTH_SHORT).show()
            } else {
                binding.favoriteBtn.setImageResource(R.drawable.img_2)
                Toast.makeText(this, "Sevimlilardan olib tashlandi", Toast.LENGTH_SHORT).show()
            }
        }


        binding.size8.setOnClickListener { selectSize(binding.size8, binding.slash8) }
        binding.size10.setOnClickListener { selectSize(binding.size10, binding.slash10) }
        binding.size38.setOnClickListener { selectSize(binding.size38, binding.slash38) }


        binding.cartBtn.setOnClickListener {
            Toast.makeText(this, "Savatchaga qo‘shildi 🛒", Toast.LENGTH_SHORT).show()
        }


        binding.buyNowBtn.setOnClickListener {
            Toast.makeText(this, "Sotib olish oynasi ochilmoqda...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun selectSize(sizeView: View, slashView: View) {


        selectedSizeView?.background = getDrawable(R.drawable.size_unselected)


        binding.slash8.visibility = View.GONE
        binding.slash10.visibility = View.GONE
        binding.slash38.visibility = View.GONE


        selectedSizeView = sizeView
        sizeView.background = getDrawable(R.drawable.size_selected)


        slashView.visibility = View.VISIBLE

        Toast.makeText(this, "${(sizeView as? android.widget.TextView)?.text} o‘lcham tanlandi", Toast.LENGTH_SHORT).show()
    }

    private fun disableSize40() {
        binding.size40.isEnabled = false
        binding.slash40.visibility = View.VISIBLE
    }
}
