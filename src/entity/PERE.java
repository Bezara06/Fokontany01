package entity;

import java.sql.*;

/**
 * ************************************************************************
 * Source File	: PERE.java Author : RD Project name : Fokontany_full* Created :
 * 30/04/2025 Modified : 30/04/2025 Description	: Definition of the class PERE
 * ************************************************************************
 */
public class PERE {
    //Inners Classifiers

    //Attributes
    private String Sexe;
    private java.lang.String nom;
    private java.lang.String prenom;
    private java.lang.String dateDeNaissance;

    //Attributes Association
    private Parent Parent;

    //Operations
    public PERE() {
    }

    public PERE(String Sexe, String nom, String prenom, String dateDeNaissance) {
        this.Sexe = Sexe;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
    }

    public PERE(String Sexe, String nom, String prenom, String dateDeNaissance, Parent Parent) {
        this.Sexe = Sexe;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
        this.Parent = Parent;
    }

//    Getters
    public String getSexe() {
        return Sexe;
    }

    public java.lang.String getNom() {
        return nom;
    }

    public java.lang.String getPrenom() {
        return prenom;
    }

    public java.lang.String getDateDeNaissance() {
        return dateDeNaissance;
    }

    public Parent getParent() {
        return Parent;
    }

//   Setters
    public void setSexe(String Sexe) {
        this.Sexe = Sexe;
    }

    public void setNom(java.lang.String nom) {
        this.nom = nom;
    }

    public void setPrenom(java.lang.String prenom) {
        this.prenom = prenom;
    }

    public void setDateDeNaissance(java.lang.String dateDeNaissance) {
        this.dateDeNaissance = dateDeNaissance;
    }

    public void setParent(Parent Parent) {
        this.Parent = Parent;
    }

    public void insertAll() throws SQLException {
        Integer idP = 0;

        java.sql.Connection con1 = ConnectDb.OpenCon();
        java.sql.Statement stat1 = con1.createStatement();
        stat1.executeUpdate("INSERT INTO parent(IDPARENT) SELECT COUNT(IDPARENT) FROM parent;");
        con1.close();

        java.sql.Connection con2 = ConnectDb.OpenCon();
        java.sql.Statement stat2 = con2.createStatement();
        java.sql.ResultSet res = stat2.executeQuery("SELECT COUNT(IDPARENT) AS ID FROM parent");
        while (res.next()) {
            idP = res.getInt("ID") - 1;
        }
        con2.close();

        java.sql.Connection con3 = ConnectDb.OpenCon();
        String query = "INSERT INTO pere(SEXE, NOM, PRENOM, DATEDENAISSANCE, IDPARENT) VALUES(?,?,?,?,?);";
        java.sql.PreparedStatement pre = con3.prepareStatement(query);
        pre.setString(1, this.getSexe());
        pre.setString(2, this.nom);
        pre.setString(3, this.prenom);
        pre.setString(4, this.dateDeNaissance);
        pre.setInt(5, idP);
        pre.executeUpdate();
        con3.close();
    }

    public void insertSome(String commande, Integer nbrParam) {

    }

} //End Class PERE

