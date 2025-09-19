package com.example.portfolio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val skillbtn = findViewById<Button>(R.id.skillbtn)
        val edubtn = findViewById<Button>(R.id.educationbtn)
        val projectbtn = findViewById<Button>(R.id.projectbtn)
        val certificationbtn = findViewById<Button>(R.id.certificationbtn)
        val socialsitebtn = findViewById<Button>(R.id.socialsitesbtn)
        val contactbtn = findViewById<Button>(R.id.contactbtn)

        skillbtn.setOnClickListener {
            val intent = Intent(this, SkillsActivity::class.java)
            startActivity(intent)
        }

        edubtn.setOnClickListener {
            val intent = Intent (this, EducationActivity::class.java)
            startActivity(intent)
        }

        projectbtn.setOnClickListener {
            val intent = Intent(this, ProjectsActivity::class.java)
            startActivity(intent)
        }

        certificationbtn.setOnClickListener {
            val intent = Intent(this, CertificationActivity::class.java)
            startActivity(intent)
        }

        skillbtn.setOnClickListener {
            val intent = Intent(this, SkillsActivity::class.java)
            startActivity(intent)
        }

        socialsitebtn.setOnClickListener {
            val intent = Intent(this, SocialSitesActivity::class.java)
            startActivity(intent)
        }

        contactbtn.setOnClickListener {
            val intent = Intent(this, ContactActivity::class.java)
            startActivity(intent)
        }
    }
}