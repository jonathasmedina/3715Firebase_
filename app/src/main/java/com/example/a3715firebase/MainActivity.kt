package com.example.a3715firebase

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : AppCompatActivity() {

    private lateinit var btLogar: Button
    private lateinit var btCriar: Button
    private lateinit var btRecSenha: Button
    private lateinit var mAuth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btLogar = findViewById(R.id.buttonLogar)
        btCriar = findViewById(R.id.buttonCriarUsuario)
        btRecSenha = findViewById(R.id.buttonRecSenha)

        mAuth = Firebase.auth

        //rec senha
        btRecSenha.setOnClickListener {
            mAuth.sendPasswordResetEmail("jonathas.medina@ifms.edu.br")
                .addOnCompleteListener {
                    if(it.isSuccessful)
                    {
                        Toast.makeText(this,"Link enviado no email.", Toast.LENGTH_SHORT).show()
                    }
                    else{
                        Toast.makeText(this,"Erro.", Toast.LENGTH_SHORT).show()
                    }
                }

        }

        //criar usuário
        btCriar.setOnClickListener {
            mAuth.createUserWithEmailAndPassword(
                "usuario.novo2@ifms.edu.br",
                "123456"
            ).addOnCompleteListener {
                if(it.isSuccessful()){

                    val user = mAuth.currentUser
                    user?.sendEmailVerification()

                    Toast.makeText(this,
                        "Usuário criado com sucesso", Toast.LENGTH_SHORT).show()
                }
                else{
                    Toast.makeText(this,"Erro ao criar usuário", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // logar com usuario
        btLogar.setOnClickListener {
            mAuth.signInWithEmailAndPassword(
                "jonathas.medina@ifms.edu.br",
                "123456"
            ).addOnCompleteListener {
                if(it.isSuccessful()){

                    val user = mAuth.currentUser
                    if(user!= null && user.isEmailVerified){
                        Toast.makeText(this, "Login efetuado com sucesso", Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this, TelaLogado::class.java))
                    }
                    else{
                        mAuth.signOut()
                        Toast.makeText(this, "Verifique sua conta", Toast.LENGTH_SHORT).show()
                    }
                }
                else{
                    Toast.makeText(this, "Erro ao logar", Toast.LENGTH_SHORT).show()

                }
            }
        }
    }
}