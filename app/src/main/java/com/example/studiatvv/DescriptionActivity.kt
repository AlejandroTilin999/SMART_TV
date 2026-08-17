package com.example.studiatvv

import android.os.Bundle
import android.widget.TextView

class DescriptionActivity : BaseActivity() {
    override val leftActivity = MainActivity::class.java
    override val rightActivity = ProblemSolvedActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_description)
        animateEntrance()

        findViewById<TextView>(R.id.tvQuienesSomosDesc).text = "PREPAHID es una empresa dedicada al desarrollo de soluciones tecnológicas. Diseñamos herramientas modernas"
        findViewById<TextView>(R.id.tvNuestroProductoDesc).text = "Sistema de Control Escolar PREPAHID\nUna plataforma para centralizar procesos académicos en un solo lugar. Permite gestionar calificaciones, asistencia, horarios y reportes."
    }
}