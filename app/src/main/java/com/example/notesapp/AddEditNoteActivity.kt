package com.example.notesapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.notesapp.data.Note
import com.example.notesapp.viewmodel.NoteViewModel
import kotlinx.coroutines.launch

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var viewModel: NoteViewModel
    private var editingNoteId: Int = -1
    private var existingNote: Note? = null

    private lateinit var etTitle: EditText
    private lateinit var etContent: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit_note)

        // 🔹 findViewById IDs लिंक करें
        etTitle = findViewById(R.id.etTitle)
        etContent = findViewById(R.id.etContent)
        btnSave = findViewById(R.id.btnSave)

        // ViewModel
        viewModel = ViewModelProvider.AndroidViewModelFactory.getInstance(application)
            .create(NoteViewModel::class.java)

        // Editing Note
        editingNoteId = intent.getIntExtra("note_id", -1)

        if (editingNoteId != -1) {
            lifecycleScope.launch {
                existingNote = viewModel.getNoteById(editingNoteId)
                existingNote?.let { note ->
                    etTitle.setText(note.title)
                    etContent.setText(note.content)
                }
            }
        }

        // Save Button Click
        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isEmpty() && content.isEmpty()) {
                Toast.makeText(this, "Please enter title or content", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (existingNote != null) {
                // Update Note
                existingNote!!.title = title
                existingNote!!.content = content
                existingNote!!.timestamp = System.currentTimeMillis()

                viewModel.update(existingNote!!)
                Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show()
                finish()

            } else {
                // Insert New Note
                val note = Note(title = title, content = content)
                viewModel.insert(note)
                Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
