package entity;

/**
 * ************************************************************************
 * Source File	: Famille.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Famille
 * ************************************************************************
 */
public class Famille {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idFamille;
    private java.lang.String NomFamille;

    //Attributes Association
    private Recu Recu[];

    private Resident Resider[];

    private String Vivre;

    //Operations
    public Famille() {
    }

    public Famille(Integer idFamille) {
        this.idFamille = idFamille;
    }

    public Famille(Integer idFamille, String NomFamille) {
        this.idFamille = idFamille;
        this.NomFamille = NomFamille;
    }

    public Famille(Integer idFamille, String NomFamille, String Vivre) {
        this.idFamille = idFamille;
        this.NomFamille = NomFamille;
        this.Vivre = Vivre;
    }

    public Famille(Integer idFamille, String NomFamille, Recu[] Recu, Resident[] Resider, String Vivre) {
        this.idFamille = idFamille;
        this.NomFamille = NomFamille;
        this.Recu = Recu;
        this.Resider = Resider;
        this.Vivre = Vivre;
    }

    public Recu[] getRecu() {
        return Recu;
    }

    public Resident[] getResider() {
        return Resider;
    }

    public String getVivre() {
        return Vivre;
    }

    public java.lang.Integer getIdFamille() {
        return idFamille;
    }

    public java.lang.String getNomFamille() {
        return NomFamille;
    }

//    Setters
    public void setIdFamille(java.lang.Integer idFamille) {
        this.idFamille = idFamille;
    }

    public void setNomFamille(java.lang.String NomFamille) {
        this.NomFamille = NomFamille;
    }

    public void setRecu(Recu[] Recu) {
        this.Recu = Recu;
    }

    public void setResider(Resident[] Resider) {
        this.Resider = Resider;
    }

    public void setVivre(String Vivre) {
        this.Vivre = Vivre;
    }

} //End Class Famille

