package com.example.personalaplication.viewmodel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.personalaplication.model.Profile
import androidx.compose.runtime.State
import com.example.personalaplication.R
/*
1. ¿Qué dato fijo voy a mostrar?
Respuesta: el Profile
2. ¿Qué cosas van a cambiar en la pantalla?
Respuesta: los estados

El ViewModel te sirve para dos cosas:
1. Guardar el perfil que la UI va a mostrar O sea, tener disponible el objeto Profile.
2. Manejar el estado de la pantalla
Por ejemplo: si una sección está visible o no
             si se expandió información
             si cambiaste de pantalla o sección
Eso conecta con el taller, porque te piden que el estado se maneje desde el ViewModel.
 */
// agregar :ViewModel() y el import
class ProfileViewModel : ViewModel(){

    //crear variable profile con la info correspondiente
    val profile = Profile(
        name = "María Paula Ramírez Gómez",
        academicProgram = "Ingeniería de Sistemas y Computación",
        semester = 5,
        description = "¡Hola! Soy María Paula, pero puedes decirme Pau. Soy estudiante de Ingeniería " +
                "de Sistemas y creé esta app como parte de mi proceso de aprendizaje. Aquí encontrarás " +
                "un poco sobre mí, mis gustos, lo que me apasiona y algunos datos curiosos.",
        age = 19,
        city = "Zipaquirá",
        email = "mariapaularamirez@ucundinamarca.edu.co",
        hobbies = listOf("Tenis", "Música", "Correr", "Viajar"),
        pastimes = listOf("Series", "Compartir en Familia"),
        favoriteSports = listOf("Tenis"),
        interests = listOf("Idiomas","Habilidades Blandas","Desarrollo", "UI/UX"),
        imageResId = R.drawable.profile_img
    )

    // Guarda el estado de si la información adicional se muestra o no
    private val _showAdditionalInfo = mutableStateOf(false)

    // Variable pública que la UI puede observar (solo lectura)
    // Expone el estado sin permitir que la UI lo modifique directamente
    val showAdditionalInfo: State<Boolean> = _showAdditionalInfo

    // Función que cambia el estado de mostrar/ocultar información adicional
    fun toggleAdditionalInfo() {

        // Invierte el valor actual: si es true pasa a false, y viceversa
        _showAdditionalInfo.value = !_showAdditionalInfo.value
    }
}