package com.example.studysmartplanner.ui.courses

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.studysmartplanner.databinding.ItemCourseBinding
import com.example.studysmartplanner.Course
class CourseAdapter(
    private val items: MutableList<Course> = mutableListOf(),
    private val listener: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.VH>() {

    inner class VH(val binding: ItemCourseBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = items[position]
        holder.binding.tvName.text = c.name
        holder.binding.tvMeta.text = "Imp:${c.importance} Dif:${c.difficulty}"

        holder.itemView.setOnClickListener { listener(c) }
    }

    override fun getItemCount() = items.size

    fun submitList(list: List<com.example.studysmartplanner.Course>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}
