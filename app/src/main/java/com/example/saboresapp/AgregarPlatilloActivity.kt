package com.example.saboresapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.saboresapp.databinding.ActivityAgregarPlatilloBinding

class AgregarPlatilloActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAgregarPlatilloBinding
    private lateinit var db: PlatillosDataBaseHelper
    private var uriImagenSeleccionada: String = ""

    private val seleccionarImagenLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            uriImagenSeleccionada = uri.toString()
            binding.ivPreviewFoto.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAgregarPlatilloBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        db = PlatillosDataBaseHelper(this)

        binding.btnSeleccionarFoto.setOnClickListener {
            seleccionarImagenLauncher.launch(arrayOf("image/*"))
        }

        binding.ivGuardar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val descripcion = binding.etDescripcion.text.toString().trim()

            if (nombre.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(
                    applicationContext,
                    getString(R.string.toast_campos_vacios),
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val platillo = Platillo(0, nombre, descripcion, uriImagenSeleccionada)
            db.guardarPlatillo(platillo)

            Toast.makeText(
                applicationContext,
                getString(R.string.toast_guardado),
                Toast.LENGTH_SHORT
            ).show()
            finish()
        }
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
