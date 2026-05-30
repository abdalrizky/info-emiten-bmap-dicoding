package com.abdalrizky.infoemiten.ui.detail

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.abdalrizky.infoemiten.R
import com.abdalrizky.infoemiten.data.model.Emiten
import com.abdalrizky.infoemiten.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide
import com.google.android.material.appbar.AppBarLayout
import dev.chrisbanes.insetter.applyInsetter

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val emiten = intent.getParcelableExtra<Emiten>(EXTRA_EMITEN) as Emiten

        binding.apply {
            toolbar.applyInsetter {
                type(statusBars = true) {
                    padding()
                }
            }
            Glide.with(this@DetailActivity).load(emiten.logo).into(ivEmitenLogo)
            collapsingToolbarLayout.title = emiten.name
            tvEmitenCode.text = emiten.code
            tvEmitenSector.text = emiten.sector
            tvEmitenSince.text = emiten.since
            tvEmitenDescription.text = emiten.description
            appbar.addOnOffsetChangedListener(AppBarLayout.OnOffsetChangedListener { _, verticalOffset ->
                if (collapsingToolbarLayout.height + verticalOffset < 2 * ViewCompat.getMinimumHeight(
                        collapsingToolbarLayout
                    )
                ) {
                    supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back_white)
                    WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false
                } else {
                    supportActionBar?.setHomeAsUpIndicator(R.drawable.ic_back_black)
                    WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true
                }
            })
            fab.setOnClickListener {
                val shareIntent: Intent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(
                        Intent.EXTRA_TEXT,
                        getString(R.string.share_message, emiten.code)
                    )
                    type = "text/plain"
                }
                startActivity(shareIntent)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return super.onSupportNavigateUp()
    }

    companion object {
        const val EXTRA_EMITEN = "extra_emiten"
    }
}