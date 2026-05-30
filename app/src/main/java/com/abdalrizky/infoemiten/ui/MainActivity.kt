package com.abdalrizky.infoemiten.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.abdalrizky.infoemiten.R
import com.abdalrizky.infoemiten.adapter.EmitenAdapter
import com.abdalrizky.infoemiten.data.model.Emiten
import com.abdalrizky.infoemiten.databinding.ActivityMainBinding
import com.abdalrizky.infoemiten.ui.detail.DetailActivity
import com.abdalrizky.infoemiten.ui.profile.ProfileActivity
import com.abdalrizky.infoemiten.utils.DummyData
import dev.chrisbanes.insetter.applyInsetter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val data = DummyData.getEmitenList()
        val adapter = EmitenAdapter(data)
        adapter.setOnItemClickCallback(object : EmitenAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Emiten) {
                Intent(this@MainActivity, DetailActivity::class.java).also {
                    it.putExtra(DetailActivity.EXTRA_EMITEN, data)
                    startActivity(it)
                }
            }
        })

        binding.apply {
            appbar.applyInsetter {
                type(statusBars = true) {
                    padding()
                }
            }
            rvEmiten.apply {
                this.adapter = adapter
                layoutManager = LinearLayoutManager(this@MainActivity)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.activity_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.btn_profile -> {
                Intent(this, ProfileActivity::class.java).also {
                    startActivity(it)
                }
            }
        }
        return super.onOptionsItemSelected(item)
    }
}