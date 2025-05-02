package entity;

/**
 * ************************************************************************
 * Source File	: Fonction.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Fonction
*************************************************************************
 */
public class Fonction {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idFonction;
    private java.lang.String NomFonction;

    //Attributes Association
    private Resident Avoir[];

    private AutreResident Appartenir[];

    //Operations
    public Fonction() {
    }

    public Fonction(Integer idFonction, String NomFonction, Resident[] Avoir, AutreResident[] Appartenir) {
        this.idFonction = idFonction;
        this.NomFonction = NomFonction;
        this.Avoir = Avoir;
        this.Appartenir = Appartenir;
    }

//    Getters
    public java.lang.Integer getIdFonction() {
        return idFonction;
    }

    public java.lang.String getNomFonction() {
        return NomFonction;
    }

    public Resident[] getAvoir() {
        return Avoir;
    }

    public AutreResident[] getAppartenir() {
        return Appartenir;
    }

//    Setters
    public void setIdFonction(java.lang.Integer idFonction) {
        this.idFonction = idFonction;
    }

    public void setNomFonction(java.lang.String NomFonction) {
        this.NomFonction = NomFonction;
    }

    public void setAvoir(Resident[] Avoir) {
        this.Avoir = Avoir;
    }

    public void setAppartenir(AutreResident[] Appartenir) {
        this.Appartenir = Appartenir;
    }

} //End Class Fonction

