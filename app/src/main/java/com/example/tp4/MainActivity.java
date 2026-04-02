package com.example.tp4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.tp4.config.DB_DAO;
import com.example.tp4.config.EtudientUtils;
import com.example.tp4.modeles.Etudient;
import com.google.android.material.snackbar.Snackbar;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
         DB_DAO dbDao=new DB_DAO(this);
       // dbDao.deleteAll();
          EtudientUtils etudientUtils = new EtudientUtils();
         //long res = dbDao.insert(new Etudient(111,"cherif","hamdi","azerty@gmail.com","mdppp"));
        Button ValidationBtn = (Button) findViewById(R.id.btn1);
        Button InscriptionBtn = (Button) findViewById(R.id.btn2);

        //Conexion
        ValidationBtn.setOnClickListener(event -> {
            EditText emailInput = (EditText) findViewById(R.id.email);
            EditText mdpInput = (EditText) findViewById(R.id.mdp);
            String email = emailInput.getText().toString();
            String mdp = mdpInput.getText().toString();

            View view = findViewById(android.R.id.content); //????
            // long resd = dbDao.insert(new Etudient(3117111,"cherif","hamdi",email,mdp));
            //String response EtudientUtils.checkLogin(email,mdp);
            Etudient res = dbDao.getEtudientByLogin(email,mdp);
           if(Objects.isNull(res))
           {
               Snackbar.make(view, "l email ou le mot de passe n existe pas", Snackbar.LENGTH_SHORT).show();
           }else{
               Snackbar.make(view, "Bienvenu ...", Snackbar.LENGTH_SHORT).show();

               Intent router = new Intent(this, DashBoard.class);
               router.putExtra("nom",res.getNom());
               router.putExtra("prenom",res.getPrenom());
               router.putExtra("matricule",res.getMatricule());
               startActivity(router);
           }
        });
        InscriptionBtn.setOnClickListener(event -> {
           // long resd = dbDao.insert(new Etudient(3117111,"cherif","hamdi",email,mdp));
            //String response EtudientUtils.checkLogin(email,mdp);


            Intent router = new Intent(this,MainActivity2.class);
            startActivity(router);
        });



         // res = dbDao.insert(new Etudient(3111,"cherif","hamdi","azerty@gmail.com","mdppp"));

        ///EditText myText =(EditText) findViewById(R.id.teeext);
        ///myText.setText(String.valueOf(String.valueOf(res)));

     /*   ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });*/

    }
}