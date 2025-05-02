package entity;


/** ************************************************************************
 * Source File	:  Resident.java
 * Author                   :  Anniella
 * Project name         :  Fokontany_full* Created                 :  30/04/2025
 * Modified   	:  30/04/2025
 * Description	:  Definition of the class Resident
 ************************************************************************* */

import java.util.*;

public class Resident {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idResident;
    private java.lang.String Nom;
    private java.lang.String Prenom;
    private java.lang.String DateDeNaissance;

    //Attributes Association
    private Facture Facture[];

    private Parent enfant[];

    private Fonction Avoir;

    private Famille Resider;

    private AutreResident Asso_1[];

    CIN CIN[];

    //Operations

    public Resident() {
    }

    public Resident(Integer idResident, String Nom, String Prenom, String DateDeNaissance, Facture[] Facture, Parent[] enfant, Fonction Avoir, Famille Resider, AutreResident[] Asso_1, CIN[] CIN) {
        this.idResident = idResident;
        this.Nom = Nom;
        this.Prenom = Prenom;
        this.DateDeNaissance = DateDeNaissance;
        this.Facture = Facture;
        this.enfant = enfant;
        this.Avoir = Avoir;
        this.Resider = Resider;
        this.Asso_1 = Asso_1;
        this.CIN = CIN;
    }
    
//    Getters

    public Integer getIdResident() {
        return idResident;
    }

    public String getNom() {
        return Nom;
    }

    public String getPrenom() {
        return Prenom;
    }

    public String getDateDeNaissance() {
        return DateDeNaissance;
    }

    public Facture[] getFacture() {
        return Facture;
    }

    public Parent[] getEnfant() {
        return enfant;
    }

    public Fonction getAvoir() {
        return Avoir;
    }

    public Famille getResider() {
        return Resider;
    }

    public AutreResident[] getAsso_1() {
        return Asso_1;
    }

    public CIN[] getCIN() {
        return CIN;
    }
    
    
//    Setters

    public void setIdResident(java.lang.Integer idResident) {
        this.idResident = idResident;
    }

    public void setNom(java.lang.String Nom) {
        this.Nom = Nom;
    }

    public void setPrenom(java.lang.String Prenom) {
        this.Prenom = Prenom;
    }

    public void setDateDeNaissance(java.lang.String DateDeNaissance) {
        this.DateDeNaissance = DateDeNaissance;
    }

    public void setFacture(Facture[] Facture) {
        this.Facture = Facture;
    }

    public void setEnfant(Parent[] enfant) {
        this.enfant = enfant;
    }

    public void setAvoir(Fonction Avoir) {
        this.Avoir = Avoir;
    }

    public void setResider(Famille Resider) {
        this.Resider = Resider;
    }

    public void setAsso_1(AutreResident[] Asso_1) {
        this.Asso_1 = Asso_1;
    }
    
} //End Class Resident

