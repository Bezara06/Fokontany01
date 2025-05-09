package entity;

import java.sql.*;

/**
 * ************************************************************************
 * Source File	: Certificat.java Author : Anniella Project name :
 * Fokontany_full* Created : 30/04/2025 Modified : 30/04/2025 Description	:
 * Definition of the class Certificat
 * ************************************************************************
 */
public class Certificat {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idCertificat;
    private java.lang.Integer PrixCertificat;

    //Attributes Association
    private Facture Facture[];

    private TypeCertificat posseder;

    private Motif contenir;

    //Operations
    public Certificat() {
    }

    public Certificat(Integer idCertificat) {
        this.idCertificat = idCertificat;
    }

    public Certificat(Integer idCertificat, Integer PrixCertificat, TypeCertificat posseder, Motif contenir) {
        this.idCertificat = idCertificat;
        this.PrixCertificat = PrixCertificat;
        this.posseder = posseder;
        this.contenir = contenir;
    }

    public Certificat(Integer idCertificat, Integer PrixCertificat, Facture[] Facture, TypeCertificat posseder, Motif contenir) {
        this.idCertificat = idCertificat;
        this.PrixCertificat = PrixCertificat;
        this.Facture = Facture;
        this.posseder = posseder;
        this.contenir = contenir;
    }

//    Getters
    public java.lang.Integer getIdCertificat() {
        return idCertificat;
    }

    public java.lang.Integer getPrixCertificat() {
        return PrixCertificat;
    }

    public Facture[] getFacture() {
        return Facture;
    }

    public TypeCertificat getPosseder() {
        return posseder;
    }

    public Motif getContenir() {
        return contenir;
    }

//    Setters
    public void setIdCertificat(java.lang.Integer idCertificat) {
        this.idCertificat = idCertificat;
    }

    public void setPrixCertificat(java.lang.Integer PrixCertificat) {
        this.PrixCertificat = PrixCertificat;
    }

    public void setFacture(Facture[] Facture) {
        this.Facture = Facture;
    }

    public void setPosseder(TypeCertificat posseder) {
        this.posseder = posseder;
    }

    public void setContenir(Motif contenir) {
        this.contenir = contenir;
    }

    public void insertAll() throws SQLException {
        final String query = "INSERT INTO certificat (IDTYPECERTIFICAT,IDMOTIF,PRIXCERTIFICAT) VALUES(?,?,?);";
        Connection con = ConnectDb.OpenCon();
        PreparedStatement pre = con.prepareStatement(query);
    }
} //End Class Certificat

