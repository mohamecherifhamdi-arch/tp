package com.example.myapplication.Model;


import java.io.Serializable;
import java.util.List;

public class Etudiant implements Serializable {
    private String gender;

    public Etudiant() {
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public Etudiant(String name, String lastName, String option, String gender) {
        this.gender = gender;
        this.option = option;
        this.name = name;
        this.lastName = lastName;
    }

    private String name;

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }





    private String lastName;
    private String option;


    public Error verify()
    {
        if(this.lastName.isEmpty())
        {

            return new Error("Verfiez Votre Nom Svp ...",1);
        }
        if(this.name.isEmpty())
        {
            return new Error("Verfiez Votre prenom Svp ...",2);
        }
        if(this.gender.equals("-1"))
        {
            return new Error("Selectionez votre Genre Svp ...",3);
        }
        if(this.option.equals("-1"))
        {
            return new Error("Selectionez votre Choix Svp ...",4);

        }
        return null;
    }

}
