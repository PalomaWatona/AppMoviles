package cl.inacap.evaluacion2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize

data class Usuario (

    var rut: String,
    var nombre: String,
    var apellido: String,
    var contrasena: Int,


) : Parcelable