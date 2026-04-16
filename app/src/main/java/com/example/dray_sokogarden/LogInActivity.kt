package com.example.dray_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class LogInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_log_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        Code comes here
//        Views Variables
        val emailEditText : EditText = findViewById(R.id.email)
        val passwordEditText : EditText = findViewById(R.id.password)
        val loginBtn : Button = findViewById(R.id.login_btn)
        val signupTxt : TextView = findViewById(R.id.signup_txt)

//        Get to signup intent
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignUpActivity::class.java
            ))
        }
//        end of signup

//        Handle login
        loginBtn.setOnClickListener {
//            Api login endpoint
            val api = "https://kmuturi.alwaysdata.net/api/signin"

//            create user form data
            val userData = RequestParams()
//            Retrieve text i.e email and password form the views
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email != "" && password != "") {
                //Add the email and password to user data
                userData.put("email", email)
                userData.put("password", password)

//            send data to the server - using ApiHelper
                val helper = ApiHelper(applicationContext)
//            Call the login function and pass our data
                helper.post_login(api, userData)
            }else {
                Toast.makeText(applicationContext, "Please fill out the form completely", Toast.LENGTH_SHORT).show()
            }

        }
    }

}