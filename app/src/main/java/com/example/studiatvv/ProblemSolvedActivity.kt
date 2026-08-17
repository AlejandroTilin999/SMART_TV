package com.example.studiatvv

import android.os.Bundle

class ProblemSolvedActivity : BaseActivity() {
    override val leftActivity = DescriptionActivity::class.java
    override val rightActivity = BenefitsActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_problem_solved)
        animateEntrance()
    }
}