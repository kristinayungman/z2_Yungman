package com.example.wearyung

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import com.google.android.material.snackbar.Snackbar

class ChatListScreen : AppCompatActivity() {

    // Список чатов как на изображении
    private val chatList = listOf(
        "Lucifer",
        "The Witcher",
        "LOST",
        "The Magicans"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)

        val listView: ListView = findViewById(R.id.chatListView)

        // Создаем кастомный адаптер для стилизации элементов списка
        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_list_item_1,
            chatList
        ) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                val textView = view.findViewById<TextView>(android.R.id.text1)

                // Настраиваем стиль текста
                textView.setTextColor(resources.getColor(android.R.color.white))
                textView.textSize = 18f
                textView.setPadding(16, 24, 16, 24)

                return view
            }
        }

        // Устанавливаем адаптер для ListView
        listView.adapter = adapter

        // Обработка нажатия на элемент списка
        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val selectedChat = chatList[position]

            // Показываем Snackbar с названием выбранного элемента
            Snackbar.make(
                listView,
                "Выбрано: $selectedChat",
                Snackbar.LENGTH_SHORT
            ).show()
        }
    }
}