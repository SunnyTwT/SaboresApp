package com.example.saboresapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class PlatillosDataBaseHelper(context: Context) : SQLiteOpenHelper(
    context,
    NOMBRE_BD,
    null,
    VERSION_BD
) {
    companion object {
        private const val NOMBRE_BD = "comida.bd"
        private const val VERSION_BD = 1
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val crearTabla = "CREATE TABLE platillos(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT, " +
                "descripcion TEXT, " +
                "imagenUri TEXT)"
        db?.execSQL(crearTabla)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        val dropTable = "DROP TABLE IF EXISTS platillos"
        db?.execSQL(dropTable)
        onCreate(db)
    }

    // ALTA (Insertar)
    fun guardarPlatillo(platillo: Platillo) {
        val db = writableDatabase
        val valores = ContentValues().apply {
            put("nombre", platillo.nombre)
            put("descripcion", platillo.descripcion)
            put("imagenUri", platillo.imagenUri)
        }
        db.insert("platillos", null, valores)
        db.close()
    }

    // CONSULTA GENERAL
    fun consultarPlatillos(): List<Platillo> {
        val listaPlatillos = mutableListOf<Platillo>()
        val db = readableDatabase
        val consulta = "SELECT * FROM platillos"
        val cursor = db.rawQuery(consulta, null)

        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
            val nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"))
            val descripcion = cursor.getString(cursor.getColumnIndexOrThrow("descripcion"))
            val imagenUri = cursor.getString(cursor.getColumnIndexOrThrow("imagenUri"))

            val platillo = Platillo(id, nombre, descripcion, imagenUri)
            listaPlatillos.add(platillo)
        }
        cursor.close()
        db.close()
        return listaPlatillos
    }

    // CONSULTA POR ID
    fun consultarPlatilloPorId(idPlatillo: Int): Platillo {
        val db = readableDatabase
        val consulta = "SELECT * FROM platillos WHERE id=$idPlatillo"
        val cursor = db.rawQuery(consulta, null)
        cursor.moveToFirst()

        val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
        val nombre = cursor.getString(cursor.getColumnIndexOrThrow("nombre"))
        val descripcion = cursor.getString(cursor.getColumnIndexOrThrow("descripcion"))
        val imagenUri = cursor.getString(cursor.getColumnIndexOrThrow("imagenUri"))

        cursor.close()
        db.close()
        return Platillo(id, nombre, descripcion, imagenUri)
    }

    // MODIFICACIÓN (Actualizar)
    fun actualizarPlatillo(platillo: Platillo) {
        val db = writableDatabase
        val valores = ContentValues().apply {
            put("nombre", platillo.nombre)
            put("descripcion", platillo.descripcion)
            put("imagenUri", platillo.imagenUri)
        }
        db.update(
            "platillos",
            valores,
            "id=?",
            arrayOf(platillo.id.toString())
        )
        db.close()
    }

    // BAJA (Eliminar)
    fun borrarPlatillo(idPlatillo: Int) {
        val db = writableDatabase
        db.delete("platillos", "id=?", arrayOf(idPlatillo.toString()))
        db.close()
    }
}
