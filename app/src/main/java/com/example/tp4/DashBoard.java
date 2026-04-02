package com.example.tp4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tp4.config.DB_DAO;
import com.example.tp4.config.EtudientUtils;
import com.example.tp4.config.adapter.EtudientAdapater;
import com.example.tp4.modeles.Etudient;

import java.util.List;

public class DashBoard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dash_board);
        Intent intent = getIntent();
        int matricule = intent.getIntExtra("matricule",0);
        String nom = intent.getStringExtra("nom");
        String prenom = intent.getStringExtra("prenom");
        TextView desc = (TextView)findViewById(R.id.descNom);
        desc.setText("Bonjour, "+nom);
        desc = (TextView) findViewById(R.id.descPrenom);
        desc.setText(prenom);
        DB_DAO dbDao=new DB_DAO(this);
        EtudientUtils etudientUtils = new EtudientUtils();
        List<Etudient> etudientList = dbDao.getAll();
        List<Etudient> filtredEtudient = etudientUtils.filterEtudient(etudientList,matricule);

        Button btn = (Button) findViewById(R.id.show);
        btn.setOnClickListener(evt->{
            showList(filtredEtudient);

        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        DB_DAO dbDao = new DB_DAO(this);
        List<Etudient> etudientList = dbDao.getAll();

        ListView lst = findViewById(R.id.lstv);
        EtudientAdapater adapter = new EtudientAdapater(this, etudientList);
        lst.setAdapter(adapter);
    }

    private void showList(List<Etudient> etudientList)
    {
        ListView lst =(ListView) findViewById(R.id.lstv);

        EtudientAdapater adapter = new EtudientAdapater(this,etudientList);
        lst.setAdapter(adapter);



    }
}