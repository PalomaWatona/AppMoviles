package cl.inacap.evaluacion2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Perfil : AppCompatActivity() {

    private lateinit var tvusuperfil: TextView
    private lateinit var tvrutperfil: TextView
    private lateinit var tvnomperfil: TextView
    private lateinit var tvapeperfil: TextView
    private lateinit var tvconperfil: TextView

    private lateinit var btnvolver: Button

    private var usu: Usuario? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvusuperfil = findViewById(R.id.tvusuperfil)
        tvrutperfil = findViewById(R.id.tvrutper)
        tvnomperfil = findViewById(R.id.tvnomper)
        tvapeperfil = findViewById(R.id.tvapeper)
        tvconperfil = findViewById(R.id.tvconper)


        btnvolver = findViewById(R.id.btnvolper)

        usu = intent.getParcelableExtra("usuario", Usuario::class.java)

        tvusuperfil.setText("Bienvenido Usuario: "+usu?.nombre+"")
        tvrutperfil.setText(usu?.rut)
        tvnomperfil.setText(usu?.nombre)
        tvapeperfil.setText(usu?.apellido)
        tvconperfil.setText(usu?.contrasena?.toString())

        botonvol()

    }//Cierre onCreate

    fun botonvol(){
        btnvolver.setOnClickListener {
            var intent = Intent(this@Perfil, Menu::class.java)
            intent.putExtra("usuario", usu)
            startActivity(intent)
        }
    }

}//Cierre Clase