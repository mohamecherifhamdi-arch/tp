package com.example.tp4.modeles;

public class Etudient {
    private Integer matricule;
    private String nom;
    private String prenom;
    private String email;
    private String mdp;

    public Etudient(int matricule,String nom, String prenom,String email,String mdp) {
        this.matricule = matricule;
        this.mdp = mdp;
        this.email = email;
        this.prenom = prenom;
        this.nom = nom;
    }

    public Etudient(  String nom, String prenom,String email,String mdp) {
        this.mdp = mdp;
        this.email = email;
        this.prenom = prenom;
        this.nom = nom;
    }

    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }
}
