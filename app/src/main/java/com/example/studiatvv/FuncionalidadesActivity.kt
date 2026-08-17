package com.example.studiatvv

import android.os.Bundle

class FuncionalidadesActivity : BaseActivity() {
    override val leftActivity = BenefitsActivity::class.java
    override val rightActivity = TecnologiasActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_funcionalidades)
        animateEntrance()
    }
}