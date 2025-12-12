package com.example.studysmartplanner

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreCourseRepository(
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance()
) : ICourseRepository {

    override suspend fun addCourse(course: Course): Course {
        // Create Firestore document reference inside "courses" collection
        val docRef = db.collection("courses").document()

        // new course with ID
        val courseWithId = course.copy(id = docRef.id,)

        // Save to Firestore
        docRef.set(courseWithId).await()

        // Return the saved course
        return courseWithId
    }
    override suspend fun getCourses(): List<Course> {
        val snapshot = db.collection("courses")
            .get()
            .await()

        return snapshot.documents.mapNotNull { it.toObject(Course::class.java) }
    }

}
