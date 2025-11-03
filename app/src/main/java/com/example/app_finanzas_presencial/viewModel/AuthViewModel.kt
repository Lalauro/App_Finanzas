package com.example.app_finanzas_presencial.viewModel

import android.app.Application
import android.os.Message
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_finanzas_presencial.data.database.AppDatabase
import com.example.app_finanzas_presencial.data.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.security.MessageDigest
import java.sql.Statement

/** manejar la autenticación de usuario
 *singlenton una cinstancia en una clase
 */
class AuthViewModel (application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState : StateFlow<AuthState> = _authState

   fun login(email: String, password: String){
        /**
         * viewModelScope.lauch = lanzar una corutine en el scope del ViewModel
         **/
        viewModelScope.launch {
            /**
             * PASO 1: Actualizar estado a Loading*/
            _authState.value = AuthState.Loading

            /**
             * Try-catch- manejo de excepciones,= captura de errores
             */

            try {
                /**
                 * PASO 2: Buscar usuario por email en la BD
                 */
                val user = userDao.getUserByEmail(email)

                /**
                 * PASO 3: Validar Credenciales
                 * */
                if (user!=null && user.passwordHash == hashPassword(password)){
                    _currentUser.value = user
                    _authState.value = AuthState.Success
                }else{
                    _authState.value = AuthState.Error("Email o contraseña incorrecto")
                }
            }catch (e: Exception){
                _authState.value = AuthState.Error("Error al iniciar sesión: ${e.message}")

            }

        }

    }

    /**
     * registrer - funcion que registra un nuevo usuario
     */
    fun registrer(name: String, email: String, password: String){
        viewModelScope.launch {
            /**
             * PASO 1: estado Loading
             */
            _authState.value = AuthState.Loading

            try {
                /**
                 * PASO 2: Verificar si el email ya existe
                 */
                val existingUser = userDao.getUserByEmail(email)
                /**
                 * if = si ya existe un usuario con ese email
                 */
                if (existingUser != null) {
                    /**
                     * email duplicado = no se puede registrar el usuario
                     */
                    _authState.value = AuthState.Error("Error email ya existe")

                    return@launch
                }
                /**
                 * PASO3: Crear nuevo usuario
                 */
                val newUser = User(
                    name = name,
                    email = email,
                    passwordHash = hashPassword(password)
                )

                /**
                 * PASO 4: Insertar en BD
                 */
                val userId = userDao.insert(newUser)
                /**
                 * PASO 5: Actualizar usuario actual con ID real
                 */
                _currentUser.value = newUser.copy(id = userId)
                _authState.value = AuthState.Success
            }catch (e: Exception){
                _authState.value = AuthState.Error("Error al registrar: ${e.message}")
                }

            }
        }

    fun logout(){
        _currentUser.value = null
        _authState.value = AuthState.Idle
    }

    private  fun hashPassword(password: String): String{
        val bytes = MessageDigest.getInstance("SHA-256").digest(password.toByteArray())
        /**
         * bytes.joinToString = Convierte colección a String
         *                      ("") = separador vacio(sin esoercios entre bytes)
         * { "%0.2". formar(it)} = Lambda que formatea cada byte
         *
         * %02x = Formato hexadecimal:
         *        % = Inicio del formato
         *        02 = Mínimo 2 digitos (rellena con 0 si es necesario)}
         *        x = Hexadeciml minúsculas (a-f)
         *
         *it = cada byte individual
         *
         * Ejemplo:
         * Byte 15 -> "0f"
         * Byte 255 -> "ff"
         *
         * Resultado :String de 64 caracteres (32 bites, que van a ir de 2 en 2 caracteres hex por byte)
         */
        return bytes.joinToString (""){"%02x".format(it) }

    }


    sealed class AuthState{
        object Idle : AuthState()
        object Loading : AuthState()

        object Success :AuthState()

        data class Error(val message: String) : AuthState()
    }
}
