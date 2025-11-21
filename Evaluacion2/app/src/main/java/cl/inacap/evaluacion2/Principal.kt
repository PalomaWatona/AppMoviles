package cl.inacap.evaluacion2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener



class Principal : AppCompatActivity() {

    private lateinit var txtusu: EditText
    private lateinit var txtcon: EditText
    private lateinit var btnini: Button
    private lateinit var btnreg: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_principal)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtusu = findViewById(R.id.txtusu)
        txtcon = findViewById(R.id.txtcon)
        btnini = findViewById(R.id.btnini)
        btnreg = findViewById(R.id.btnreg)


        botonLogin()
        botonRegistro()
        desactivarFlecha()


    }//Cierra el onCreate

    fun botonLogin(){
        btnini.setOnClickListener {
            if(txtusu.text.toString().trim().isEmpty() || txtcon.text.toString().trim().isEmpty()){
                Toast.makeText(this@Principal, "Debe ingresar usuario y contraseña", Toast.LENGTH_SHORT).show()
            }else{
                var nom = txtusu.text.toString().trim().uppercase()
                var con = txtcon.text.toString().toInt()
                var ape = ""
                var rut = ""
                var estado = false

                var dbref = FirebaseDatabase.getInstance().getReference("Usuario")

                dbref.addListenerForSingleValueEvent(object: ValueEventListener{
                    override fun onDataChange(snapshot: DataSnapshot) {
                        for(x in snapshot.getChildren()){
                            if(nom.equals(x.child("nombre").getValue().toString(), ignoreCase = true) && con == x.child("contrasena").getValue().toString().toInt()){

                                estado = true
                                ape = x.child("apellido").getValue().toString()
                                rut = x.child("rut").getValue().toString()

                                var usu = Usuario(rut, nom, ape, con)
                                var intent = Intent(this@Principal, Menu::class.java)
                                intent.putExtra("usuario", usu)
                                startActivity(intent)



                            }
                        }

                        if(estado == false){

                            txtusu.setText("")
                            txtcon.setText("")

                            Toast.makeText(this@Principal, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                        }

                    }//Cierra el onDataChange

                    override fun onCancelled(error: DatabaseError) {
                        TODO("Not yet implemented")
                    }
                })


            }
        }
    } //Ciera botonLogin

    fun botonRegistro(){
        btnreg.setOnClickListener {
            var intent = Intent(this@Principal, Registrar::class.java)
            startActivity(intent)
        }
    }

    fun desactivarFlecha(){
        onBackPressedDispatcher.addCallback(this) {

        }
    }
} //Cierra la clase Principal