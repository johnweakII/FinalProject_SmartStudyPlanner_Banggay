package com.example.studysmartplanner.ui.courses

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.studysmartplanner.databinding.FragmentCourseListBinding
import com.example.studysmartplanner.viewmodel.CourseViewModel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CourseListFragment : Fragment() {

    private var _binding: FragmentCourseListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CourseViewModel by viewModels()
    private lateinit var adapter: CourseAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCourseListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = CourseAdapter { course ->
            // TODO: Open edit dialog here
        }

        binding.rvCourses.adapter = adapter

        binding.fabAdd.setOnClickListener {
            // TODO: Show add dialog
        }

        lifecycleScope.launch {
            viewModel.courses.collectLatest { list ->
                adapter.submitList(list)
            }
        }

        viewModel.loadCourses()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
