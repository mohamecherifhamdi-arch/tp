package com.example.tp4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tp4.config.DB_DAO;
import com.example.tp4.modeles.Etudient;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

public class Details extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_details);
        Intent intent = getIntent();
        int matricule = intent.getIntExtra("matricule", 0);
        String nom = intent.getStringExtra("nom");
        String prenom = intent.getStringExtra("prenom");
        String email = intent.getStringExtra("email");

        TextView inputNom = (TextView)findViewById(R.id.detailNom);
        TextView inputPrenom = (TextView)findViewById(R.id.detailPrenom);
        TextView inputemail = (TextView)findViewById(R.id.detailEmail);
        inputNom.setText(nom);
        inputPrenom.setText(prenom);
        inputemail.setText(email);

        Button btn = (Button) findViewById(R.id.delete);
        btn.setOnClickListener(evt->{
            DB_DAO dbDao=new DB_DAO(this);
           int res = dbDao.DeleteEtudient(matricule);
            View view = findViewById(android.R.id.content);
            Intent toDash = new Intent(this, DashBoard.class);
            startActivity(toDash);


        });
    }
}