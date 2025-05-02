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
        Connection con = ConnectDb.OpenCon();
        /*Statement stat = con.createStatement();
        stat.executeQuery("select count(idparent) INTO @id From parent; INSERT into parent values(@id);");*/
        Statement sta = con.createStatement();
        ResultSet idPs = sta.executeQuery("select count(idparent) INTO @id From parent; SELECT @id;");
        int idP = 0;
        while (idPs.next()) {
            idP = idPs.getInt(1) - 1;
            System.out.println(idP);
        }
        /*String query = "INSERT INTO pere(IDPARENT, SEXE, NOM, PRENOM, DATEDENAISSANCE) VALUES(?,?,?,?,?);";
        PreparedStatement stats = ConnectDb.Prepare(query);
        stats.setInt(1, idP);
        stats.setString(2, this.getSexe());
        stats.setString(3, this.getNom());
        stats.setString(4, this.getPrenom());
        stats.setString(5, this.getDateDeNaissance());
        stats.executeUpdate();*/
    }

    public void insertSome(String commande, Integer nbrParam) {

    }

} //End Class PERE

