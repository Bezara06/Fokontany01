package entity;

import java.sql.SQLException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * ************************************************************************
 * Source File	: Cotisation.java Author : Anniella Project name :
 * Fokontany_full* Created : 30/04/2025 Modified : 30/04/2025 Description	:
 * Definition of the class Cotisation
 * ************************************************************************
 */
public class Cotisation {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idCotisation;
    private java.lang.Integer PrixCotisation;

    //Attributes Association
    private Recu Recu[];

    private TypeCotisation Composer;

    //Operations
    public Cotisation() {
    }

    public Cotisation(Integer idCotisation, Integer PrixCotisation, TypeCotisation Composer) {
        this.idCotisation = idCotisation;
        this.PrixCotisation = PrixCotisation;
        this.Composer = Composer;
    }

    public Cotisation(Integer idCotisation, Integer PrixCotisation, Recu[] Recu, TypeCotisation Composer) {
        this.idCotisation = idCotisation;
        this.PrixCotisation = PrixCotisation;
        this.Recu = Recu;
        this.Composer = Composer;
    }

//    Getters
    public java.lang.Integer getIdCotisation() {
        return idCotisation;
    }

    public java.lang.Integer getPrixCotisation() {
        return PrixCotisation;
    }

    public Recu[] getRecu() {
        return Recu;
    }

    public TypeCotisation getComposer() {
        return Composer;
    }

//    Setters
    public void setIdCotisation(java.lang.Integer idCotisation) {
        this.idCotisation = idCotisation;
    }

    public void setPrixCotisation(java.lang.Integer PrixCotisation) {
        this.PrixCotisation = PrixCotisation;
    }

    public void setRecu(Recu[] Recu) {
        this.Recu = Recu;
    }

    public void setComposer(TypeCotisation Composer) {
        this.Composer = Composer;
    }

    public void insertAll() {
        try {
            final String insert = "INSERT INTO cotisation VALUES(?,?,?) ";
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement(insert);

            pre.setInt(1, this.getIdCotisation());
            pre.setInt(2, this.Composer.getIdTypeCotisation());
            pre.setInt(3, this.getPrixCotisation());
            pre.executeUpdate();

            con.close();
//            pre.set
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de serveur!");
        }
    }

} //End Class Cotisation

