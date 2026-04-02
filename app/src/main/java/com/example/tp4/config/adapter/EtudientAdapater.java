package com.example.tp4.config.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.tp4.Details;
import com.example.tp4.R;
import com.example.tp4.modeles.Etudient;

import java.util.List;
import java.util.stream.Collectors;


public class EtudientAdapater extends BaseAdapter {
    private Context context;
    private List<Etudient> etudientList;

    public EtudientAdapater(Context context, List<Etudient> etudientList) {
        this.context = context;
        this.etudientList = etudientList;
    }

    @Override
    public int getCount() {
        return etudientList.size();
    }

    @Override
    public Etudient getItem(int position) {
        return etudientList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.activity_adapter_layout, parent, false);
        }

        TextView input = convertView.findViewById(R.id.input1);
        TextView input2 = convertView.findViewById(R.id.input2);
      //  TextView input3 = convertView.findViewById(R.id.input3);

        Etudient etudient = getItem(position);
        input.setText(etudient.getNom());
        input2.setText(etudient.getPrenom());
        //input3.setText(etudient.getEmail());
        Button btnDetails = convertView.findViewById(R.id.show);

        btnDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, Details.class);
            intent.putExtra("matricule",etudient.getMatricule());
            intent.putExtra("nom", etudient.getNom());
            intent.putExtra("prenom", etudient.getPrenom());
            intent.putExtra("email", etudient.getEmail());
            context.startActivity(intent);
        });

        return convertView;
    }

}

