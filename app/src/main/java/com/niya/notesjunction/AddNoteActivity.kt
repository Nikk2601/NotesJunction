package com.niya.notesjunction

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.niya.notesjunction.databinding.AddNotesActivityBinding

class AddNoteActivity: AppCompatActivity() {

    private lateinit var binding: AddNotesActivityBinding
    private lateinit var db: NoteDBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = AddNotesActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = NoteDBHelper(this)

        binding.saveButton.setOnClickListener {
            val title = binding.titleEditText.text.toString()
            val content = binding.contentEditText.text.toString()
            val note = Note(0, title, content)
            db.insertNote(note)
            finish()
            Toast.makeText(this, "Note Saved!", Toast.LENGTH_SHORT).show()
        }
    }

}