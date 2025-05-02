package entity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * ************************************************************************
 * Source File	: MERE.java Author : RD Project name : Fokontany_full* Created :
 * 30/04/2025 Modified : 30/04/2025 Description	: Definition of the class MERE
 * ************************************************************************
 */
public class MERE {
    //Inners Classifiers

    //Attributes
    private String Sexe;
    private java.lang.String nom;
    private java.lang.String prenom;
    private java.lang.String dateDeNaissance;
    public ConnectDb connexion = new ConnectDb();
    //Attributes Association
    private Parent Parent_2;

    //Operations
    public MERE() {
    }

    public MERE(String Sexe, String nom, String prenom, String dateDeNaissance, Parent Parent_2) {
        this.Sexe = Sexe;
        this.nom = nom;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
        this.Parent_2 = Parent_2;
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

    public Parent getParent_2() {
        return Parent_2;
    }

    //    Setters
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

    public void setParent_2(Parent Parent_2) {
        this.Parent_2 = Parent_2;
    }

    public void insertAll() throws SQLException {
        connexion.OpenCon();
        connexion.CreatStatements();
        Statement stat = connexion.getStat();
        stat.executeQuery("select count(idparent) INTO @id From parent; INSERT into parent values(@id);");
        ResultSet idPs = stat.executeQuery("select count(idparent) INTO @id From parent;");
        int idP = 0;
        while (idPs.next()) {
            idP = idPs.getInt(1) - 1;
        }
        String query = "INSERT INTO mere(IDPARENT, SEXE, NOM, PRENOM, DATEDENAISSANCE) VALUES(?,?,?,?,?);";
        PreparedStatement stats = connexion.Prepare(query);
        stats.setInt(1, idP);
        stats.setString(2, this.getSexe());
        stats.setString(3, this.getNom());
        stats.setString(4, this.getPrenom());
        stats.setString(5, this.getDateDeNaissance());
        stats.executeUpdate();
    }

} //End Class MERE

