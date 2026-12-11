package com.example.saboresapp

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.saboresapp.databinding.ActivityNosotrosBinding

class NosotrosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNosotrosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNosotrosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.op_inicio -> {
                finish()
                true
            }
            R.id.op_nosotros -> true
            R.id.op_info -> {
                AlertDialog.Builder(this)
                    .setTitle(getString(R.string.app_name))
                    .setMessage(getString(R.string.desc_equipo))
                    .setPositiveButton(getString(R.string.btn_cerrar), null)
                    .show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
