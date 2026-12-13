
package com.example.pequenascriaturasmovil

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var layoutLogin: View
    private lateinit var layoutBienvenida: View
    private lateinit var etCorreo: EditText
    private lateinit var etContrasena: EditText
    private lateinit var tvMensaje: TextView
    private lateinit var tvUsuario: TextView

    // Credenciales de prueba
    private val correoPrueba = "usuario@pequenascriaturas.com"
    private val contrasenaPrueba = "123456"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias de los elementos
        layoutLogin = findViewById(R.id.layoutLogin)
        layoutBienvenida = findViewById(R.id.layoutBienvenida)
        etCorreo = findViewById(R.id.etCorreo)
        etContrasena = findViewById(R.id.etContrasena)
        tvMensaje = findViewById(R.id.tvMensaje)
        tvUsuario = findViewById(R.id.tvUsuario)

        val btnIniciarSesion = findViewById<Button>(R.id.btnIniciarSesion)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)

        // Evento para iniciar sesión
        btnIniciarSesion.setOnClickListener {
            iniciarSesion()
        }

        // Evento para cerrar sesión
        btnCerrarSesion.setOnClickListener {
            cerrarSesion()
        }
    }

    private fun iniciarSesion() {

        val correo = etCorreo.text.toString().trim()
        val contrasena = etContrasena.text.toString()

        tvMensaje.visibility = View.GONE

        // Validar campos vacíos
        if (correo.isEmpty() || contrasena.isEmpty()) {
            mostrarMensaje("Por favor, completa todos los campos.")
            return
        }

        // Validar formato del correo
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            mostrarMensaje("Ingresa un correo electrónico válido.")
            return
        }

        // Validar credenciales
        if (correo == correoPrueba && contrasena == contrasenaPrueba) {

            tvUsuario.text = "Has iniciado sesión como:\n$correo"

            layoutLogin.visibility = View.GONE
            layoutBienvenida.visibility = View.VISIBLE

        } else {
            mostrarMensaje("Correo o contraseña incorrectos.")
            etContrasena.text.clear()
        }
    }

    private fun mostrarMensaje(mensaje: String) {
        tvMensaje.text = mensaje
        tvMensaje.visibility = View.VISIBLE
    }

    private fun cerrarSesion() {

        etCorreo.text.clear()
        etContrasena.text.clear()

        tvMensaje.visibility = View.GONE

        layoutBienvenida.visibility = View.GONE
        layoutLogin.visibility = View.VISIBLE

        Toast.makeText(
            this,
            "Sesión cerrada correctamente.",
            Toast.LENGTH_SHORT
        ).show()
    }
}
