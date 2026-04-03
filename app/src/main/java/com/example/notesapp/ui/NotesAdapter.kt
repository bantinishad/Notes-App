package com.example.notesapp.ui



import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapp.R
import com.example.notesapp.data.Note

class NotesAdapter(
    private var list: List<Note>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    interface OnItemClickListener {
        fun onEdit(note: Note)
        fun onDelete(note: Note)
    }

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvContent: TextView = itemView.findViewById(R.id.tvContent)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(v)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = list[position]
        holder.tvTitle.text = note.title
        holder.tvContent.text = note.content
        holder.tvTime.text = java.text.SimpleDateFormat("dd MMM yyyy, HH:mm", java.util.Locale.getDefault())
            .format(java.util.Date(note.timestamp))

        holder.itemView.setOnClickListener {
            listener.onEdit(note)
        }

        holder.btnDelete.setOnClickListener {
            listener.onDelete(note)
        }
    }

    override fun getItemCount(): Int = list.size

    fun submitList(newList: List<Note>) {
        list = newList
        notifyDataSetChanged()
    }
}
