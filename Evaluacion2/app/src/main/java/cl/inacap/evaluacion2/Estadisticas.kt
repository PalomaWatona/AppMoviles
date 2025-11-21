package cl.inacap.evaluacion2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Estadisticas : AppCompatActivity() {

    private lateinit var tvusuestadisticas: TextView
    private lateinit var btnvolver: Button

    private var usu: Usuario? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_estadisticas)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvusuestadisticas = findViewById(R.id.tvusuestadisticas)
        btnvolver = findViewById(R.id.btnvolestadisticas)

        usu = intent.getParcelableExtra("usuario", Usuario::class.java)

        tvusuestadisticas.setText("Bienvenido Usuario: "+usu?.nombre+"")

        botonvol()

    }//Cierra onCreate

    fun botonvol(){
        btnvolver.setOnClickListener {
            var intent = Intent(this@Estadisticas, Menu::class.java)
            intent.putExtra("usuario", usu)
            startActivity(intent)
        }
    }
}//Cierra Clase