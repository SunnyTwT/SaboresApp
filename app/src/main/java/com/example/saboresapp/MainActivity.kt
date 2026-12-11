package com.example.saboresapp

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.saboresapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: PlatillosDataBaseHelper
    private lateinit var adaptadorPlatillos: AdaptadorPlatillos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        db = PlatillosDataBaseHelper(this)
        adaptadorPlatillos = AdaptadorPlatillos(db.consultarPlatillos(), this)

        binding.rvPlatillos.layoutManager = LinearLayoutManager(this)
        binding.rvPlatillos.adapter = adaptadorPlatillos

        binding.fbAgregar.setOnClickListener {
            startActivity(Intent(applicationContext, AgregarPlatilloActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        adaptadorPlatillos.refrescarLista(db.consultarPlatillos())
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.op_inicio -> true
            R.id.op_nosotros -> {
                startActivity(Intent(this, NosotrosActivity::class.java))
                true
            }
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
