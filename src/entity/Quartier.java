package entity;

/**
 * ************************************************************************
 * Source File	: Quartier.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Quartier
 * ************************************************************************
 */
public class Quartier {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idQuartier;
    private java.lang.String NomQuartier;

    //Attributes Association
    private Famille Vivre[];

    private Adresse Habiter[];

    //Operations
    public Quartier() {
    }

    public Quartier(Integer idQuartier, String NomQuartier, Famille[] Vivre, Adresse[] Habiter) {
        this.idQuartier = idQuartier;
        this.NomQuartier = NomQuartier;
        this.Vivre = Vivre;
        this.Habiter = Habiter;
    }

//    Getters
    public java.lang.Integer getIdQuartier() {
        return idQuartier;
    }

    public java.lang.String getNomQuartier() {
        return NomQuartier;
    }

    public Famille[] getVivre() {
        return Vivre;
    }

    public Adresse[] getHabiter() {
        return Habiter;
    }

//    Setters
    public void setIdQuartier(java.lang.Integer idQuartier) {
        this.idQuartier = idQuartier;
    }

    public void setNomQuartier(java.lang.String NomQuartier) {
        this.NomQuartier = NomQuartier;
    }

    public void setVivre(Famille[] Vivre) {
        this.Vivre = Vivre;
    }

    public void setHabiter(Adresse[] Habiter) {
        this.Habiter = Habiter;
    }

} //End Class Quartier

