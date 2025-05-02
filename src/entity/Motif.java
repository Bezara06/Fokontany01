package entity;

/**
 * ************************************************************************
 * Source File	: Motif.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Motif
*************************************************************************
 */
public class Motif {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idMotif;
    private java.lang.String Motif;

    //Attributes Association
    private Certificat contenir[];

    //Operations

    public Motif() {
    }

    public Motif(Integer idMotif, String Motif, Certificat[] contenir) {
        this.idMotif = idMotif;
        this.Motif = Motif;
        this.contenir = contenir;
    }
    
    
//    Getters

    public java.lang.Integer getIdMotif() {
        return idMotif;
    }

    public java.lang.String getMotif() {
        return Motif;
    }

    public Certificat[] getContenir() {
        return contenir;
    }
    
    
//    Setters

    public void setIdMotif(java.lang.Integer idMotif) {
        this.idMotif = idMotif;
    }

    public void setMotif(java.lang.String Motif) {
        this.Motif = Motif;
    }

    public void setContenir(Certificat[] contenir) {
        this.contenir = contenir;
    }
    
} //End Class Motif

