package com.example.biometricos8b.activitys

import android.widget.Toast
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

@Composable
fun LoginActivity(onAutenticacionExitosa: ()-> Unit) {
    val contex = LocalContext.current
    val activity = contex  as? FragmentActivity

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bitacora",
            style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if(activity != null){
                    /*Lanzar biometricos**/
                    lanzarBiometricos(activity, onAutenticacionExitosa)
                }else{
                    Toast.makeText(contex, "No se pudo iniciar la autenticacion",
                        Toast.LENGTH_SHORT).show()
                }
            }
        ) {
            Text("Iniciar Sesion")
        }
    }
}

/**Metodo para lanzar los biometricos **/
fun lanzarBiometricos(activity: FragmentActivity,
                      onAutenticacionEcitosa: () -> Unit)
{
    val ejecutor = ContextCompat.getMainExecutor(activity)

    val biometricPrompt= BiometricPrompt(activity, ejecutor,
        object: BiometricPrompt.AuthenticationCallback(){

            override fun onAuthenticationError(
                errorCode: Int,
                errString: CharSequence
            ) {
                super.onAuthenticationError(errorCode, errString)
                Toast.makeText(activity, "Error $errString",
                    Toast.LENGTH_SHORT).show()
            }

            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                super.onAuthenticationSucceeded(result)
                Toast.makeText(activity, "Autenticacion Exitosa",
                    Toast.LENGTH_SHORT).show()
                onAutenticacionEcitosa()
            }

            override fun onAuthenticationFailed() {
                super.onAuthenticationFailed()
                Toast.makeText(activity, "Huella no reconocida, intente de nuevo",
                    Toast.LENGTH_SHORT).show()
            }
        })

    val propInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle("Autenticacion Biometrica")
        .setSubtitle("Inicia sesion utilizando tu huella")
        .setNegativeButtonText("Cancelar")
        .build()

    biometricPrompt.authenticate(propInfo)

}
