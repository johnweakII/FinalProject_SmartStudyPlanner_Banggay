package com.example.studysmartplanner.data.remote

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.example.studysmartplanner.domain.models.Course
import kotlinx.coroutines.tasks.await

class FirestoreService(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val auth get() = Firebase.auth

    private fun userCollection() = firestore.collection("users").document(auth.uid ?: throw Exception("Not signed in"))

    suspend fun addCourse(course: Course): Course {
        val coll = userCollection().collection("courses")
        val docRef = coll.document()
        course.id = docRef.id
        course.createdAt = com.google.firebase.Timestamp.now()
        docRef.set(course).await()
        return course
    }

    suspend fun updateCourse(course: Course) {
        val docRef = userCollection().collection("courses").document(course.id)
        docRef.set(course).await()
    }

    suspend fun deleteCourse(courseId: String) {
        userCollection().collection("courses").document(courseId).delete().await()
    }

    suspend fun getCourses(): List<Course> {
        val snap = userCollection().collection("courses").get().await()
        return snap.toObjects(Course::class.java)
    }

    // Real-time streaming (optional)
    fun observeCourses(onChange: (List<Course>) -> Unit, onError: (Exception) -> Unit) {
        userCollection().collection("courses")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error)
                    return@addSnapshotListener
                }
                val courses = snapshot?.toObjects(Course::class.java) ?: emptyList()
                onChange(courses)
            }
    }
}
