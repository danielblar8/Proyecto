package mx.edu.itesca.proyecto

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvName = findViewById<TextView>(R.id.tvPatientName)
        val tvEval = findViewById<TextView>(R.id.tvLastEvaluation)
        val btnNewEval = findViewById<Button>(R.id.btnNewEvaluation)

        // Recibir datos desde el Dashboard
        val name = intent.getStringExtra("patientName")
        val lastEval = intent.getStringExtra("lastEvaluation")

        tvName.text = name ?: "Paciente desconocido"
        tvEval.text = lastEval ?: "Sin evaluaciones registradas"

        // Acción para nueva evaluación
        btnNewEval.setOnClickListener {
            Toast.makeText(this, "Iniciar nueva evaluación para $name", Toast.LENGTH_SHORT).show()
            // Aquí podrías navegar a la pantalla de instrumentos (MMSE, Tinetti, etc.)
        }
    }
}
