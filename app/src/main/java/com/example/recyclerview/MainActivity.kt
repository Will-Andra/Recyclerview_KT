package com.example.recyclerview

import android.icu.lang.UCharacter
import android.os.Bundle
import android.widget.Adapter
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        recyclerView = findViewById(R.id.recycler)

        //lista
        val lista = listOf<Mensagem>(
            Mensagem("João Silva", "Olá Pessoal!", "13:30"),
            Mensagem("Maria Silva", "Boa tarde família!", "13:35"),
            Mensagem("José Silva", "Eita povo animado!", "13:37"),
            Mensagem("Chiquinho Silva", "Kd o povo!", "13:50"),
            Mensagem ("Marcos Silva", "Olá Pessoal!", "13:55"),
            Mensagem("Jonas Silva", "Boa tarde família!", "14:35"),
            Mensagem("Luisa Silva", "Novidades!", "15:37"),
            Mensagem("Manu Silva", "Kd o povo!", "17:00"),
            Mensagem ("Zezinho Silva", "Olá Pessoal!", "17:55"),
            Mensagem("Juvenal Silva", "Boa tarde família!", "18:35"),
            Mensagem("Marisa Silva", "Novidades!", "18:37"),
            Mensagem("Mariana Silva", "Kd o povo!", "19:00")
        )

        //Adapter
        recyclerView.adapter = AdapterMsg(lista)

        //Recycler
        recyclerView.layoutManager = LinearLayoutManager(this, RecyclerView.VERTICAL, false)

    }
}