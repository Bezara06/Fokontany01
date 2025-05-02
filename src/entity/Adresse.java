package entity;

import java.sql.SQLException;

/**
 * ************************************************************************
 * Source File	: Adresse.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Adresse
 * ************************************************************************
 */
public class Adresse {
    //Inners Classifiers

    //Attributes
    private java.lang.String Lot;
    private java.lang.String Plle;
    private java.lang.String Carreau;

    //Attributes Association
    private Quartier Habiter;
    ConnectDb connexion = new ConnectDb();

    //Operations
    public Adresse() {
    }

    public Adresse(String Lot, String Plle, String Carreau, Quartier Habiter) {
        this.Lot = Lot;
        this.Plle = Plle;
        this.Carreau = Carreau;
        this.Habiter = Habiter;
    }

//    Getters
    public java.lang.String getLot() {
        return Lot;
    }

    public java.lang.String getPlle() {
        return Plle;
    }

    public java.lang.String getCarreau() {
        return Carreau;
    }

    public Quartier getHabiter() {
        return Habiter;
    }

//    Setters
    public void setLot(String Lot) {
        this.Lot = Lot;
    }

    public void setPlle(String Plle) {
        this.Plle = Plle;
    }

    public void setCarreau(String Carreau) {
        this.Carreau = Carreau;
    }

    public void setHabiter(Quartier Habiter) {
        this.Habiter = Habiter;
    }

    public void insertAll() throws SQLException {
        connexion.OpenCon();
        String query = "INSERT INTO ADRESSE(LOT, IDQUARTIER, PLLE, CARREAU) VALUES(?,?,?,?)";
        java.sql.PreparedStatement pre = connexion.Prepare(query);
    }

} //End Class Adresse

