package com.example.notesapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.data.Note
import com.example.notesapp.ui.NotesAdapter
import com.example.notesapp.viewmodel.NoteViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(), NotesAdapter.OnItemClickListener {

    private lateinit var viewModel: NoteViewModel
    private lateinit var adapter: NotesAdapter

    private lateinit var rvNotes: RecyclerView
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        rvNotes = findViewById(R.id.rvNotes)
        fabAdd = findViewById(R.id.fabAdd)


        viewModel = ViewModelProvider.AndroidViewModelFactory.getInstance(application)
            .create(NoteViewModel::class.java)


        adapter = NotesAdapter(emptyList(), this)
        rvNotes.layoutManager = LinearLayoutManager(this)
        rvNotes.adapter = adapter


        viewModel.allNotes.observe(this) { notes ->
            adapter.submitList(notes)
        }


        fabAdd.setOnClickListener {
            val i = Intent(this, AddEditNoteActivity::class.java)
            startActivity(i)
        }
    }

    override fun onEdit(note: Note) {
        val i = Intent(this, AddEditNoteActivity::class.java)
        i.putExtra("note_id", note.id)
        startActivity(i)
    }

    override fun onDelete(note: Note) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Delete")
            .setMessage("Are you sure you want to delete this note?")
            .setPositiveButton("Yes") { _, _ ->
                viewModel.delete(note)
            }
            .setNegativeButton("No", null)
            .show()
    }
}
