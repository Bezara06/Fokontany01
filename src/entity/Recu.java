package entity;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * ************************************************************************
 * Source File	: Recu.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Recu
 * ************************************************************************
 */
public class Recu {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idRecu;
    private java.lang.String DateRecu;

    //Attributes Association
    private Cotisation idCotisation;
    private Famille idFamille;

    //Operations
    public Recu() {
    }

    public Recu(String DateRecu, Cotisation idCotisation, Famille idFamille) {
        this.DateRecu = DateRecu;
        this.idCotisation = idCotisation;
        this.idFamille = idFamille;
    }

    public Recu(Integer idRecu, String DateRecu, Cotisation idCotisation, Famille idFamille) {
        this.idRecu = idRecu;
        this.DateRecu = DateRecu;
        this.idCotisation = idCotisation;
        this.idFamille = idFamille;
    }

    public Recu(Integer idRecu, String DateRecu) {
        this.idRecu = idRecu;
        this.DateRecu = DateRecu;
    }

//    Getters
    public java.lang.Integer getIdRecu() {
        return idRecu;
    }

    public java.lang.String getDateRecu() {
        return DateRecu;
    }

//    Setters
    public void setIdRecu(java.lang.Integer idRecu) {
        this.idRecu = idRecu;
    }

    public void setDateRecu(java.lang.String DateRecu) {
        this.DateRecu = DateRecu;
    }

    public void insertAll() {
        try {
            final String insert = "INSERT INTO RECU(IDFAMILLE,IDCOTISATION,DATERECU) VALUES(?,?,?)";
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement(insert);

            pre.setInt(1, this.idFamille.getIdFamille());
            pre.setInt(2, this.idCotisation.getIdCotisation());
            pre.setString(3, this.getDateRecu());
            pre.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(Recu.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

} //End Class Recu

