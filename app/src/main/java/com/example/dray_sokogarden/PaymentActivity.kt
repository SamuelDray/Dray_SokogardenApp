package com.example.dray_sokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        code comes here
//        Create variables for our views
        val productNameTxt : TextView = findViewById(R.id.product_name)
        val productDescTxt : TextView = findViewById(R.id.product_description)
        val productCostTxt : TextView = findViewById(R.id.product_cost)
        val productImageView : ImageView = findViewById(R.id.product_image)

//        Retrieve product info passed inside intent
        val productName = intent.getStringExtra("product_name")
        val productDesc = intent.getStringExtra("product_description")
        val productImage = intent.getStringExtra("product_image")
        val productCost = intent.getIntExtra("product_cost", 0)
        val productId = intent.getIntExtra("product_id", 0)

//        Put the data inside the corresponding views
        productNameTxt.text = productName
        productDescTxt.text = productDesc
        productCostTxt.text = "Ksh $productCost"

//        Base url for the image
        val imgUrl = "https://kmuturi.alwaysdata.net/static/images/$productImage"

//        Use glide library to load the image
        Glide.with(applicationContext)
            .load(imgUrl)
            .placeholder(R.mipmap.ic_launcher)
            .into(productImageView)

//        handle m-pesa payment

//        find views first
        val phoneEditText : EditText = findViewById(R.id.mpesa_txt)
        val payNowBtn : Button = findViewById(R.id.pay_btn)

//        payNowBtn on click listener
        payNowBtn.setOnClickListener {
//            define data
            val data = RequestParams()

//            Retrieve  data from view
            val phone  = phoneEditText.text.toString()

            if (phone == "" || phone.length < 10) {
                Toast.makeText(applicationContext, "Enter a valid number", Toast.LENGTH_SHORT).show()
            }else {
//                Add data(phone and amount) to data variable
                data.put("phone", phone)
                data.put("amount", productCost)

//                define api mpesa endpoint
                val api = "https://kmuturi.alwaysdata.net/api/mpesa_payment"

//                get helper to make api request
                val helper = ApiHelper(applicationContext)
                helper.post(api, data)
            }
        }
    }
}