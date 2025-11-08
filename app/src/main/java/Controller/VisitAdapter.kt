package Controller

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import Entity.Visit
import Entity.Person
import Data.MemoryDataManager
import cr.ac.utn.practicaltest.R
import android.content.Intent
import cr.ac.utn.practicaltest.VisitFormActivity


class VisitAdapter(private val visitList: List<Visit>) :
    RecyclerView.Adapter<VisitAdapter.VisitViewHolder>() {

    class VisitViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val visitorName: TextView = itemView.findViewById(R.id.txtVisitorName)
        val residentName: TextView = itemView.findViewById(R.id.txtResidentName)
        val dateHour: TextView = itemView.findViewById(R.id.txtVisitDateHour)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_visit, parent, false)
        return VisitViewHolder(view)
    }

    override fun onBindViewHolder(holder: VisitViewHolder, position: Int) {
        val visit = visitList[position]

        // Obtener nombre del residente usando MemoryDataManager
        val resident = MemoryDataManager.getById(visit.ResidentID)
        val fullResidentName = resident?.FullName() ?: "Desconocido"

        holder.visitorName.text = visit.VisitorName
        holder.residentName.text = "Residente: $fullResidentName"
        holder.dateHour.text = "${visit.VisitDate} - ${visit.VisitHour}"
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context

            val intent = Intent(context, VisitFormActivity::class.java)

            // Enviamos los datos al formulario
            intent.putExtra("visitId", visit.ID)

            context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int = visitList.size
}
