package com.example.studiatvv

import android.os.Bundle

class MainActivity : BaseActivity() {
    override val rightActivity = DescriptionActivity::class.java

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        animateEntrance()
    }
}