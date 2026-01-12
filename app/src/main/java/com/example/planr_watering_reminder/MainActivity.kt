package com.example.planr_watering_reminder

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.planr_watering_reminder.AddPlantActivity
import com.example.planr_watering_reminder.DatabaseHelper
import com.example.planr_watering_reminder.PlantAdapter
import com.example.planr_watering_reminder.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var adapter: PlantAdapter
    private lateinit var rvPlants: RecyclerView

    //1 Sambung ke database
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)

        rvPlants = findViewById(R.id.rvPlants)
        val fab = findViewById<FloatingActionButton>(R.id.fabAddPlant)

        rvPlants.layoutManager = LinearLayoutManager(this)


        refreshPlantList()

        fab.setOnClickListener {
            val intent = Intent(this, AddPlantActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * This function is triggered:
     * - When the app first starts
     * - When returning from AddPlantActivity (via onResume)
     * - When a user clicks the "Watered" button (via Task 3 logic in the Adapter)
     */

    //2
    private fun refreshPlantList() {
        val plants = dbHelper.getAllPlants()


        adapter = PlantAdapter(plants, dbHelper) {
            refreshPlantList()
        }

        rvPlants.adapter = adapter
    }


    override fun onResume() {
        super.onResume()
        refreshPlantList()
    }
}