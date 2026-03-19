package mx.edu.itesca.proyecto

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Modelo de datos
data class Patient(val name: String, val lastEvaluation: String)

class PatientAdapter(
    private val patients: List<Patient>,
    private val onItemClick: (Patient) -> Unit
) : RecyclerView.Adapter<PatientAdapter.PatientViewHolder>() {

    class PatientViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val name: TextView = itemView.findViewById(R.id.tvPatientName)
        val lastEvaluation: TextView = itemView.findViewById(R.id.tvLastEvaluation)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PatientViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.patient, parent, false) // ojo: aquí debe ser item_patient.xml
        return PatientViewHolder(view)
    }

    override fun onBindViewHolder(holder: PatientViewHolder, position: Int) {
        val patient = patients[position]
        holder.name.text = patient.name
        holder.lastEvaluation.text = patient.lastEvaluation

        // Click en la tarjeta
        holder.itemView.setOnClickListener {
            onItemClick(patient)
        }
    }

    override fun getItemCount(): Int = patients.size
}
