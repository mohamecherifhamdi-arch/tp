package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.Model.Error;
import com.example.myapplication.Model.Etudiant;

import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

        public void submit(View view) {
            String opts;
            if (((CheckBox) findViewById(R.id.op1)).isChecked() && ((CheckBox) findViewById(R.id.op2)).isChecked()) {
                opts = "Session de certification et"+ "Hackaton";}
            else if (((CheckBox) findViewById(R.id.op2)).isChecked()) {
                opts="Session de certification";}
            else if (((CheckBox) findViewById(R.id.op1)).isChecked()) {
                opts="Hackaton ";
            }
            else {
                opts="-1";
            }

            final int selectedGenederId = ((RadioGroup) findViewById(R.id.gender_id)).getCheckedRadioButtonId();
            Etudiant etd = new Etudiant(((EditText) findViewById(R.id.lastName_id)).getText().toString(),
                    ((EditText) findViewById(R.id.name_id)).getText().toString(),
                    opts,
                    selectedGenederId!=-1?((RadioButton) findViewById(selectedGenederId)).getText().toString():"-1");
            Error error = etd.verify();
            if (Objects.isNull(error)) {
                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setTitle("ATTENTION !");
                builder.setMessage("Voulez vous enregistrer?");
                builder.setPositiveButton("OUI", (dialog, which) -> {
                    Intent intent = new Intent(getApplicationContext(), DisplayActivity.class);
                    intent.putExtra("name", etd.getName());
                    intent.putExtra("gender", etd.getGender());
                    intent.putExtra("lastName", etd.getLastName());
                    intent.putExtra("option", etd.getOption());
                    startActivity(intent);

                    Toast.makeText(getApplicationContext(), "Données enregistrées", Toast.LENGTH_SHORT).show();
                });
                builder.setNegativeButton("ANNULER", (dialog, which) -> {
                    dialog.dismiss();
                });
                AlertDialog dialog = builder.create();
                dialog.show();
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.parseColor("#E91E63"));
                dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.parseColor("#E91E63"));

            } else {
                Toast.makeText(getApplicationContext(), error.getDescription(), Toast.LENGTH_SHORT).show();
            }
        }










}