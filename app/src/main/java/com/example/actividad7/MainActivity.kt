package com.example.actividad7

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.ContentView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/*
1.- Implementar dentro del xml, el método onclick="capturarEvento"
    en cada botón y desde la clase MainActivity, deberéis de implementar
    ese método comprobando el id de cada uno de los botones.

2.- Ahora toca hacerlo a partir del MainActivity. El MainActivity,
    de manera explítica el método onclick(view : View). Dentro hay que comprobar el
    id de cada uno de los tres botones. Recordar que debéis quitar de cada botón la
    propiedad onclick. También os recuerdo, que hay que hacer
    on btn_1.setActionListener(this),tbn_2.setActionListener(this), tbn_3.setActionListener(this).
    La bala/cartucho, es el propio MainActivity.

3.- Ahora toca con expresiones lambda. A cada botón, hay que cargarle su actionListener
    de manera individual, por tanto ponemos la expresión que hay que ejecutar en la invocación
    del onclick.
 */
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val boton1: Button = findViewById(R.id.button1)
        val boton2: Button = findViewById(R.id.button2)
        val boton3: Button = findViewById(R.id.button3)


        boton1.setOnClickListener {
            Toast.makeText(this, "Hola,clase", Toast.LENGTH_SHORT).show()
        }
        boton2.setOnClickListener {
            Toast.makeText(this, "NO SALUDO", Toast.LENGTH_SHORT).show()
        }
        boton3.setOnClickListener {
            Toast.makeText(this, "Hola,saludo", Toast.LENGTH_SHORT).show()
        }

        }
}