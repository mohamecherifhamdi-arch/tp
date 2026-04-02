package com.example.tp4.config;

import android.content.ContentValues;

import com.example.tp4.modeles.Etudient;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class EtudientUtils {
    ContentValues toConeteValues(Etudient etudient) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("nom", etudient.getNom());
        contentValues.put("prenom", etudient.getPrenom());
        contentValues.put("email", etudient.getEmail());
        contentValues.put("mdp", etudient.getMdp());
        return contentValues;
    }

    public ContentValues toLoginConetent(String email, String mdp) {
        ContentValues cnt = new ContentValues();
        cnt.put("email", email);
        cnt.put("mdp", mdp);
        return cnt;
    }

    public String checkInscription(Etudient etudient,String confirmationMDP) {
        if (Objects.isNull(etudient.getNom()) || !etudient.getNom().matches("[a-zA-Z]+")) {
            return "verfiez votre nom svp !!!";
        }
        if (Objects.isNull(etudient.getPrenom()) || !etudient.getPrenom().matches("[a-zA-Z]+")) {
            return "verfiez votre Prenom svp !!!";
        }
        //verife selon le pattern de mail proposr par android valeure de mail
        if (Objects.isNull(etudient.getEmail()) || !android.util.Patterns.EMAIL_ADDRESS.matcher(etudient.getEmail()).matches()) {
            return "verfiez votre Email svp !!!";
        }
        if (Objects.isNull(etudient.getMdp()) || etudient.getMdp().isEmpty() || !etudient.getMdp().equals(confirmationMDP)) {
            return "verfiez votre Mot de passe svp !!!";
        }
        return null;
    }
    public List<Etudient> filterEtudient(List<Etudient>lst, int matricule)
    {
        return lst.stream().filter(etudient -> etudient.getMatricule() != matricule).collect(Collectors.toList());
    }
}
