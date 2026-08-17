package com.example.studiatvv

import android.os.Bundle

class CreditosActivity : BaseActivity() {
    override val leftActivity = TecnologiasActivity::class.java
    override val rightActivity = ContactoActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_creditos)
        animateEntrance()
    }
}