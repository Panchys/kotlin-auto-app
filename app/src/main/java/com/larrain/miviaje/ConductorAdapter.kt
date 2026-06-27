package com.larrain.miviaje

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

data class Conductor(val nombre: String, val foto: Int)

class ConductorAdapter(
    private val context: Context,
    private val conductores: List<Conductor>
) : BaseAdapter() {

    override fun getCount() = conductores.size
    override fun getItem(pos: Int) = conductores[pos]
    override fun getItemId(pos: Int) = pos.toLong()

    override fun getView(pos: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_conductor, parent, false)
        val conductor = conductores[pos]
        view.findViewById<ImageView>(R.id.imgConductor).setImageResource(conductor.foto)
        view.findViewById<TextView>(R.id.txtNombreConductor).text = conductor.nombre
        return view
    }
}