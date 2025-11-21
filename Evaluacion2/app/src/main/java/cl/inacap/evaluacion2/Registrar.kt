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
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class Registrar : AppCompatActivity() {


    private lateinit var txtrutreg: TextView
    private lateinit var txtnomreg: TextView
    private lateinit var txtapereg: TextView
    private lateinit var txtconreg: TextView
    private lateinit var btnregregistrar: Button
    private lateinit var btnvolregistrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registrar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtrutreg = findViewById(R.id.txtrutreg)
        txtnomreg = findViewById(R.id.txtnomreg)
        txtapereg = findViewById(R.id.txtapereg)
        txtconreg = findViewById(R.id.txtconreg.toString().toInt())

        btnregregistrar = findViewById(R.id.btnregregistrar)
        btnvolregistrar = findViewById(R.id.btnvolregistrar)

        botonRegistrar()
        botonVolver()

    }//Cierra el onCreate

    fun botonVolver(){
        btnvolregistrar.setOnClickListener {
            var intent = Intent(this@Registrar, Principal::class.java)
            startActivity(intent)
        }
    }
    fun botonRegistrar(){
        btnregregistrar.setOnClickListener {
            if (txtrutreg.text.toString().trim().isEmpty() || txtnomreg.text.toString().trim().isEmpty() || txtapereg.text.toString().trim().isEmpty() || txtconreg.text.toString().isEmpty()) {
                Toast.makeText(this, "Debe llenar todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                var rut = txtrutreg.text.toString()
                var nom = txtnomreg.text.toString()
                var ape = txtapereg.text.toString()
                var con = txtconreg.text.toString().toInt()

                var estado = false

                var dbref = FirebaseDatabase.getInstance().getReference("Usuario")

                dbref.addValueEventListener(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        for(x in snapshot.children) {
                            if(rut == x.child("rut").getValue().toString()) {
                                estado = true
                                Toast.makeText(this@Registrar, "Rut ya registrado", Toast.LENGTH_SHORT).show()
                                txtrutreg.setText("")
                                break
                            }

                        }

                        if(estado == false){
                            var usuario = Usuario(rut, nom, ape, con)
                            dbref.push().setValue(usuario)
                            Toast.makeText(this@Registrar, "Usuario registrado", Toast.LENGTH_SHORT).show()
                            txtrutreg.setText("")
                            txtnomreg.setText("")
                            txtapereg.setText("")
                            txtconreg.setText("")
                        }

                    }//Cierra onDataChange

                    override fun onCancelled(error: DatabaseError) {
                        TODO("Not yet implemented")
                    }

                })

            }
        }
    }


}//Cierra la Clase