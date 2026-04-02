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
import com.example.tp4.config.EtudientUtils;
import com.example.tp4.modeles.Etudient;
import com.google.android.material.snackbar.Snackbar;

import java.util.Objects;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        Button inscriptionBtn = (Button) findViewById(R.id.inscriptionBtn);
        inscriptionBtn.setOnClickListener(event -> {
            EtudientUtils etudientUtils = new EtudientUtils();
            TextView inscriNomeInput = (TextView) findViewById(R.id.inscriNom);
            TextView inscriPrenomInput = (TextView) findViewById(R.id.inscriPrenom);
            TextView inscriEmailInput = (TextView) findViewById(R.id.inscriEmail);
            TextView inscriMdp = (TextView) findViewById(R.id.inscriMdp);
            TextView inscriConfirm = (TextView) findViewById(R.id.inscriconf);
            View view = findViewById(android.R.id.content); //????

            Etudient inscription = (new Etudient(
                    inscriNomeInput.getText().toString(),
                    inscriPrenomInput.getText().toString(),
                    inscriEmailInput.getText().toString(),
                    inscriMdp.getText().toString()));
            String errorMessage = etudientUtils.checkInscription(inscription, inscriConfirm.getText().toString());
            if (Objects.nonNull(errorMessage)) {
                Snackbar.make(view, "Inscription échouée  : " + errorMessage, Snackbar.LENGTH_SHORT).show();
            } else {
               // Snackbar.make(view, "Etudiant enregistré avec succès", Snackbar.LENGTH_SHORT).show();
                DB_DAO dbDao=new DB_DAO(this);
                long res = dbDao.insert(inscription);
                if(res>0)
                {
                    Intent intent = new Intent(this,MainActivity.class);
                    startActivity(intent);
                }
                else{
                    Snackbar.make(view, "Inscription échouée  ...",Snackbar.LENGTH_SHORT).show();

                }


            }


        });

    }
}
