package cr.ac.utn.practicaltest

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import Controller.VisitController
import Entity.Visit
import java.time.LocalDate

class VisitFormActivity : AppCompatActivity() {

    private lateinit var controller: VisitController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_visit_form)

        controller = VisitController(this)

        // Referencias a los EditText
        val txtVisitId = findViewById<EditText>(R.id.txtVisitId)
        val txtResidentId = findViewById<EditText>(R.id.txtResidentId)
        val txtVisitorName = findViewById<EditText>(R.id.txtVisitorName)
        val txtVisitHour = findViewById<EditText>(R.id.txtTime)
        val txtReason = findViewById<EditText>(R.id.txtReason)
        val btnSaveVisit = findViewById<Button>(R.id.btnSaveVisit)

        //Recibe el visitId desde el RecyclerView (si viene)
        val visitId = intent.getStringExtra("visitId")

        //LSi viene visitId → estamos EDITANDO. Cargar los datos en los campos.
        if (visitId != null) {
            val visit = controller.getVisitById(visitId)

            if (visit != null) {
                txtVisitId.setText(visit.ID)
                txtResidentId.setText(visit.ResidentID)
                txtVisitorName.setText(visit.VisitorName)
                txtVisitHour.setText(visit.VisitHour)
                txtReason.setText(visit.Reason)
            }
        }

        btnSaveVisit.setOnClickListener {

            try {

                val visit = Visit(
                    txtVisitId.text.toString(),
                    txtResidentId.text.toString(),
                    txtVisitorName.text.toString(),
                    LocalDate.now(), // fecha automática temporal
                    txtVisitHour.text.toString(),
                    txtReason.text.toString()
                )

                //Si hay visitId, actualiza. Si no hay, agrega.
                if (visitId != null)
                    controller.updateVisit(visit)
                else
                    controller.addVisit(visit)

                Toast.makeText(this, "Visita guardada correctamente", Toast.LENGTH_SHORT).show()
                finish()

            } catch (e: Exception) {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
            }
        }
    }

}
