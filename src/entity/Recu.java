package entity;

/**
 * ************************************************************************
 * Source File	: Recu.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Recu
 * ************************************************************************
 */
public class Recu {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idRecu;
    private java.lang.String DateRecu;

    //Attributes Association
    //Operations
    public Recu() {
    }

    public Recu(Integer idRecu, String DateRecu) {
        this.idRecu = idRecu;
        this.DateRecu = DateRecu;
    }

//    Getters
    public java.lang.Integer getIdRecu() {
        return idRecu;
    }

    public java.lang.String getDateRecu() {
        return DateRecu;
    }

//    Setters
    public void setIdRecu(java.lang.Integer idRecu) {
        this.idRecu = idRecu;
    }

    public void setDateRecu(java.lang.String DateRecu) {
        this.DateRecu = DateRecu;
    }

} //End Class Recu

