package com.example.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder

class AdapterMsg(val lista: List<Mensagem>): Adapter<AdapterMsg.AdapterViewHolder>() {


    inner class AdapterViewHolder(itemView: View): ViewHolder(itemView) {
        val txtNome: TextView = itemView.findViewById(R.id.text_nome)
        val txtMsg: TextView = itemView.findViewById(R.id.text_msg)
        val txtHorario: TextView = itemView.findViewById(R.id.text_horario)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AdapterViewHolder {

    val view = LayoutInflater
        .from( parent.context )
        .inflate(R.layout.item_view, parent, false)
        return AdapterViewHolder( view )
    }

    override fun onBindViewHolder(
        holder: AdapterViewHolder,
        position: Int
    ) {
        val listaMsg = lista[position]
        holder.txtNome.text = listaMsg.nome
        holder.txtMsg.text = listaMsg.mensagem
        holder.txtHorario.text = listaMsg.hora
    }

    override fun getItemCount(): Int {
        return lista.size
    }



}