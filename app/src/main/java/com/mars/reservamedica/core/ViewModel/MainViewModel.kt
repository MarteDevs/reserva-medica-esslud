package com.mars.reservamedica.core.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.mars.reservamedica.core.model.CategoryModel
import com.mars.reservamedica.core.model.DoctorModel

class MainViewModel: ViewModel() {
    private val db = FirebaseDatabase.getInstance()
    private val _categories = MutableLiveData<List<CategoryModel>>(emptyList())
    val category: LiveData<List<CategoryModel>> = _categories
    private var categoryLoaded = false

    private val _doctors = MutableLiveData<List<DoctorModel>>(emptyList())
    val doctors: LiveData<List<DoctorModel>> = _doctors
    private var doctorsLoaded = false

    fun loadCategories(force: Boolean = false) {
        if (categoryLoaded && !force) return

        categoryLoaded = true
        val ref = db.getReference("Category")

        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val items = mutableListOf<CategoryModel>()
                for (child in snapshot.children) {
                    child.getValue(CategoryModel::class.java)?.let { items.add(it) }
                }
                _categories.value = items
            }

            override fun onCancelled(error: DatabaseError) {
                categoryLoaded = false
            }
        })
    }

    fun loadDoctors(force: Boolean = false) {
        if (doctorsLoaded && !force) return

        doctorsLoaded = true
        val ref = db.getReference("Doctors")

        ref.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val items = mutableListOf<DoctorModel>()
                for (child in snapshot.children) {
                    child.getValue(DoctorModel::class.java)?.let { items.add(it) }
                }
                _doctors.value = items
            }

            override fun onCancelled(error: DatabaseError) {
                doctorsLoaded = false
            }
        })
    }
}
