package cr.ac.utn.practicaltest

import Controller.VisitAdapter
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import Controller.VisitController

class VisitActivity : AppCompatActivity() {

    private lateinit var visitController: VisitController
    private lateinit var recycler: RecyclerView
    private lateinit var btnAddVisit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_visit)

        visitController = VisitController(this)

        recycler = findViewById(R.id.recyclerVisits)
        btnAddVisit = findViewById(R.id.btnAddVisit)

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = VisitAdapter(visitController.getAllVisits())

        btnAddVisit.setOnClickListener {
            val intent = Intent(this, VisitFormActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        recycler.adapter = VisitAdapter(visitController.getAllVisits())
    }
}

