package mx.edu.itesca.proyecto

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DashboardActivity : AppCompatActivity() {
    private lateinit var rvPatients: RecyclerView
    private lateinit var fabAddPatient: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        rvPatients = findViewById(R.id.rvPatients)
        fabAddPatient = findViewById(R.id.fabAddPatient)

        rvPatients.layoutManager = LinearLayoutManager(this)
        rvPatients.adapter = PatientAdapter(getDummyPatients()) { patient ->
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("patientName", patient.name)
            intent.putExtra("lastEvaluation", patient.lastEvaluation)
            startActivity(intent)
        }

        fabAddPatient.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun getDummyPatients(): List<Patient> {
        return listOf(
            Patient("Juan Pérez", "Última evaluación: 12/03/2026"),
            Patient("María López", "Última evaluación: 10/02/2026")
        )
    }
}
