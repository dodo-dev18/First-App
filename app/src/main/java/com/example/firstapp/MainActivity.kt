
package com.example.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FormulaireScreen()
        }
    }
}

@Composable
fun FormulaireScreen() {

    val bleu = Color(0xFF1769D2)
    val bleuClair = Color(0xFFEAF3FF)


    var nom by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Gestion de la validation
    var formulaireSoumis by remember { mutableStateOf(false) }

    // Contraintes
    val erreurNom = nom.trim().length < 3

    val erreurEmail = !android.util.Patterns.EMAIL_ADDRESS
        .matcher(email.trim())
        .matches()

    val erreurPassword = password.length < 8

    // Vérification générale
    val formulaireValide =
        !erreurNom && !erreurEmail && !erreurPassword

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = bleuClair
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(24.dp)
                    )
                    .padding(24.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Créer un compte",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = bleu
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Veuillez remplir les informations suivantes",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(30.dp))

                // Champ Nom
                OutlinedTextField(
                    value = nom,
                    onValueChange = { nom = it },
                    label = { Text("Nom") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = formulaireSoumis && erreurNom
                )

                if (formulaireSoumis && erreurNom) {
                    Text(
                        text = "Le nom doit contenir au moins 3 caractères",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                // Champ E-mail
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Adresse e-mail") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    ),
                    singleLine = true,
                    isError = formulaireSoumis && erreurEmail
                )

                if (formulaireSoumis && erreurEmail) {
                    Text(
                        text = "Veuillez saisir une adresse e-mail valide",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(15.dp))

                // cree Champ Mot de passe
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Mot de passe") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation =
                        PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    singleLine = true,
                    isError = formulaireSoumis && erreurPassword
                )

                if (formulaireSoumis && erreurPassword) {
                    Text(
                        text = "Le mot de passe doit contenir au moins 8 caractères",
                        color = MaterialTheme.colorScheme.error,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                // Bouton Inscription
                Button(
                    onClick = {
                        formulaireSoumis = true

                        if (formulaireValide) {
                            // Traitement de l'inscription
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = bleu
                    )
                ) {
                    Text(
                        text = "S'inscrire",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Message de confirmation
                if (formulaireSoumis && formulaireValide) {
                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = "Formulaire valide !",
                        color = Color(0xFF16833B),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormulairePreview() {
    FormulaireScreen()
}
