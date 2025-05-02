package entity;

/**
 * ************************************************************************
 * Source File	: Facture.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Facture
*************************************************************************
 */
public class Facture {
    //Inners Classifiers

    //Attributes 
    private java.lang.Integer idFacture;
    private java.lang.String dateFacture;

    //Attributes Association
    //Operations

    public Facture() {
    }

    public Facture(Integer idFacture, String dateFacture) {
        this.idFacture = idFacture;
        this.dateFacture = dateFacture;
    }
    
    
//    Getters

    public java.lang.Integer getIdFacture() {
        return idFacture;
    }

    public java.lang.String getDateFacture() {
        return dateFacture;
    }
    
    
//    Setters

    public void setIdFacture(java.lang.Integer idFacture) {
        this.idFacture = idFacture;
    }

    public void setDateFacture(java.lang.String dateFacture) {
        this.dateFacture = dateFacture;
    }
    
} //End Class Facture

