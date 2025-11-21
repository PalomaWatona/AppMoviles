package cl.inacap.evaluacion2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ManipularDispositivo : AppCompatActivity() {

    private lateinit var tvusumanipular: TextView
    private lateinit var btnactivar: Button
    private lateinit var btndesactivar: Button
    private lateinit var btnvolver: Button

    private var usu: Usuario? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_manipular_dispositivo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvusumanipular = findViewById(R.id.tvusumanipular)
        btnvolver = findViewById(R.id.btnvolper)
        btnactivar = findViewById(R.id.btnact)
        btndesactivar = findViewById(R.id.btndes)



        usu = intent.getParcelableExtra("usuario", Usuario::class.java)

        tvusumanipular.setText("Bienvenido Usuario: "+usu?.nombre+"")


        botonActivar()
        botonDesactivar()
        botonvol()

    }//Cierra el onCreate

    fun botonActivar() {
        btnactivar.setOnClickListener {
            Toast.makeText(this@ManipularDispositivo, "Dispositivo Encendido", Toast.LENGTH_SHORT).show()
        }
    }

    fun botonDesactivar() {
        btndesactivar.setOnClickListener {
            Toast.makeText(this@ManipularDispositivo, "Dispositivo Apagado", Toast.LENGTH_SHORT).show()
        }
    }

    fun botonvol(){
        btnvolver.setOnClickListener {
            var intent = Intent(this@ManipularDispositivo, Menu::class.java)
            intent.putExtra("usuario", usu)
            startActivity(intent)
        }
    }
}//Cierra la Clase