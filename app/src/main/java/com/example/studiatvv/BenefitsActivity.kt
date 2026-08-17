package com.example.studiatvv

import android.os.Bundle

class BenefitsActivity : BaseActivity() {
    override val leftActivity = ProblemSolvedActivity::class.java
    override val rightActivity = FuncionalidadesActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_benefits)
        animateEntrance()
    }
}