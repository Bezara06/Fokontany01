package entity;

/**
 * ************************************************************************
 * Source File	: AutreResident.java Author : Anniella Project name :
 * Fokontany_full* Created : 30/04/2025 Modified : 30/04/2025 Description	:
 * Definition of the class AutreResident
*************************************************************************
 */
import java.util.*;

public class AutreResident {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idAutre;

    //Attributes Association
    private Resident Asso_1;

    private Fonction Appartenir;

    //Operations

    public AutreResident() {
    }

    public AutreResident(Integer idAutre, Resident Asso_1, Fonction Appartenir) {
        this.idAutre = idAutre;
        this.Asso_1 = Asso_1;
        this.Appartenir = Appartenir;
    }
    
//    Getters

    public java.lang.Integer getIdAutre() {
        return idAutre;
    }

    public Resident getAsso_1() {
        return Asso_1;
    }

    public Fonction getAppartenir() {
        return Appartenir;
    }
    
    
//    Setters

    public void setIdAutre(java.lang.Integer idAutre) {
        this.idAutre = idAutre;
    }

    public void setAsso_1(Resident Asso_1) {
        this.Asso_1 = Asso_1;
    }

    public void setAppartenir(Fonction Appartenir) {
        this.Appartenir = Appartenir;
    }
    
} //End Class AutreResident

