package com.example.ejemplomysql

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley

class MainActivity : AppCompatActivity() {

    lateinit var edit1: EditText
    lateinit var edit2: EditText
    lateinit var edit3: EditText
    lateinit var edit4: EditText

    lateinit var btn1: Button

    lateinit var requestQueue: RequestQueue
    lateinit var stringRequest: StringRequest
    var url : String = "http://localhost/BDescuela/"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edit1 = findViewById(R.id.EditText0)
        edit2 = findViewById(R.id.EditText1)
        edit3 = findViewById(R.id.EditText2)
        edit4 = findViewById(R.id.EditText3)

        btn1 = findViewById(R.id.Button1)

        btn1.setOnClickListener {
            guardar()
        }
    }

    private fun guardar(){
        requestQueue = Volley.newRequestQueue(this@MainActivity)

        stringRequest = object : StringRequest(Method.PUT,"${url}guardar.php",
            Response.Listener{

                Toast.makeText(this@MainActivity, "Registro guardado", Toast.LENGTH_SHORT).show()
                edit1.text.clear()
                edit2.text.clear()
                edit3.text.clear()
                edit4.text.clear()
            },
            Response.ErrorListener{

            }){
            override fun GetParams(): HashMap<String, String>{
                var parametros = HashMap<String, String>()

                parametros.put("matr", edit1.text.toString())
                parametros.put("nom", edit2.text.toString())
                parametros.put("carr", edit3.text.toString())
                parametros.put("tel", edit4.text.toString())
                return parametros
            }

        }
        requestQueue.add(stringRequest)
    }
}