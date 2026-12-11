package com.example.saboresapp

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView

class AdaptadorPlatillos(
    private var platillos: List<Platillo>,
    context: Context
) : RecyclerView.Adapter<AdaptadorPlatillos.PlatilloViewHolder>() {

    private var db: PlatillosDataBaseHelper = PlatillosDataBaseHelper(context)

    class PlatilloViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemFoto: ImageView = itemView.findViewById(R.id.ivFotoItem)
        val itemNombre: TextView = itemView.findViewById(R.id.tvNombreItem)
        val itemDescripcion: TextView = itemView.findViewById(R.id.tvDescItem)
        val itemEditar: ImageView = itemView.findViewById(R.id.ivEditar)
        val itemEliminar: ImageView = itemView.findViewById(R.id.ivEliminar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlatilloViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_platillo, parent, false)
        return PlatilloViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlatilloViewHolder, position: Int) {
        val platillo = platillos[position]
        val contexto = holder.itemView.context

        holder.itemNombre.text = platillo.nombre
        holder.itemDescripcion.text = platillo.descripcion

        // aqui se carga la imagen
        if (platillo.imagenUri.isNotEmpty()) {
            try {
                holder.itemFoto.setImageURI(Uri.parse(platillo.imagenUri))
            } catch (e: Exception) {
                holder.itemFoto.setImageResource(R.drawable.icon_comida)
            }
        } else {
            holder.itemFoto.setImageResource(R.drawable.icon_comida)
        }

        // aqui se implementa la que se pueda tocar la tarjeta y lo muestra
        holder.itemView.setOnClickListener {
            AlertDialog.Builder(contexto)
                .setTitle(platillo.nombre)
                .setMessage(platillo.descripcion)
                .setPositiveButton(contexto.getString(R.string.btn_cerrar), null)
                .show()
        }

        // el boton de editar
        holder.itemEditar.setOnClickListener {
            val intent = Intent(contexto, ActualizarPlatilloActivity::class.java).apply {
                putExtra("id_platillo", platillo.id)
            }
            contexto.startActivity(intent)
        }

        // el boton de eliminar con las tostadas
        
        holder.itemEliminar.setOnClickListener {
            AlertDialog.Builder(contexto)
                .setTitle(contexto.getString(R.string.dialog_eliminar_titulo))
                .setMessage(contexto.getString(R.string.dialog_eliminar_mensaje))
                .setPositiveButton(contexto.getString(R.string.btn_si)) { _, _ ->
                    db.borrarPlatillo(platillo.id)
                    refrescarLista(db.consultarPlatillos())
                    Toast.makeText(
                        contexto,
                        contexto.getString(R.string.toast_eliminado),
                        Toast.LENGTH_SHORT
                    ).show()
                }
                .setNegativeButton(contexto.getString(R.string.btn_no), null)
                .show()
        }
    }

    override fun getItemCount(): Int {
        return platillos.size
    }

    fun refrescarLista(nuevaLista: List<Platillo>) {
        platillos = nuevaLista
        notifyDataSetChanged()
    }
}
