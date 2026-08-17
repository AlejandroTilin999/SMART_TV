package com.example.studiatvv

import android.os.Bundle

class TecnologiasActivity : BaseActivity() {
    override val leftActivity = FuncionalidadesActivity::class.java
    override val rightActivity = CreditosActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tecnologias)
        animateEntrance()
    }
}