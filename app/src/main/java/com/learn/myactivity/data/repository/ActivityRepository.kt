package com.learn.myactivity.data.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.learn.myactivity.data.model.MyActivity
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class ActivityRepository(
    private val firestore: FirebaseFirestore,
    private val userId: String
) {

    private val ref =
        firestore.collection("users")
            .document(userId)
            .collection("activities")

    // 🔥 REALTIME LIST
    fun getActivities(): Flow<List<MyActivity>> = callbackFlow {
        val listener = ref
            .orderBy("date")
            .addSnapshotListener { snapshot, error ->

                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }

                val list = snapshot?.documents?.mapNotNull { doc ->
                    doc.toObject(MyActivity::class.java)?.copy(id = doc.id)
                } ?: emptyList()

                trySend(list)
            }

        awaitClose { listener.remove() }
    }

    suspend fun addActivity(activity: MyActivity) {
        ref.add(activity).await()
    }

    suspend fun deleteActivity(id: String) {
        ref.document(id).delete().await()
    }

    suspend fun updateActivity(activity: MyActivity) {
        ref.document(activity.id).set(activity).await()
    }
}
