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

    /**
     *
     * @param idCotisation
     * @param PrixCotisation
     * @param Composer
     */
    public Cotisation(Integer idCotisation, Integer PrixCotisation, TypeCotisation Composer) {
        this.idCotisation = idCotisation;
        this.PrixCotisation = PrixCotisation;
        this.Composer = Composer;
    }

    /**
     *
     * @param idCotisation
     * @param PrixCotisation
     * @param Recu
     * @param Composer
     */
    public Cotisation(Integer idCotisation, Integer PrixCotisation, Recu[] Recu, TypeCotisation Composer) {
        this.idCotisation = idCotisation;
        this.PrixCotisation = PrixCotisation;
        this.Recu = Recu;
        this.Composer = Composer;
    }

//    Getters
    /**
     *
     * @return
     */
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
    /**
     *
     * @param idCotisation
     */
    public void setIdCotisation(java.lang.Integer idCotisation) {
        this.idCotisation = idCotisation;
    }

    /**
     *
     * @param PrixCotisation
     */
    public void setPrixCotisation(java.lang.Integer PrixCotisation) {
        this.PrixCotisation = PrixCotisation;
    }

    /**
     *
     * @param Recu
     */
    public void setRecu(Recu[] Recu) {
        this.Recu = Recu;
    }

    /**
     *
     * @param Composer
     */
    public void setComposer(TypeCotisation Composer) {
        this.Composer = Composer;
    }

    /**
     * Inserer tous les elements de Cotisation dans DB
     */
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

