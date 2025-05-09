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
    private String Habiter;
    ConnectDb connexion = new ConnectDb();

    //Operations
    public Adresse() {
    }

    public Adresse(String Lot, String Plle, String Carreau, String Habiter) {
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

    public String getHabiter() {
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

    public void setHabiter(String Habiter) {
        this.Habiter = Habiter;
    }

    public void insertAll() throws SQLException {
        java.sql.Connection con = connexion.OpenCon();
        String query = "INSERT INTO ADRESSE(LOT, QUARTIER, PLLE, CARREAU) VALUES(?,?,?,?)";
        java.sql.PreparedStatement pre = con.prepareStatement(query);

        pre.setString(1, this.getLot());
        pre.setString(2, this.getHabiter());
        pre.setString(3, this.getPlle());
        pre.setString(4, this.getCarreau());
        pre.executeUpdate();
        con.close();
    }

} //End Class Adresse

