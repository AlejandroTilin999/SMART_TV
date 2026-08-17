package com.example.studiatvv

import android.os.Bundle

class ContactoActivity : BaseActivity() {
    override val leftActivity = CreditosActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contacto)
        animateEntrance()
    }
}