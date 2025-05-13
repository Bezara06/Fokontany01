package entity;

import java.sql.SQLException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * ************************************************************************
 * Source File	: Motif.java Author : Anniella Project name : Fokontany_full*
 * Created : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the
 * class Motif
 * ************************************************************************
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

    public Motif(Integer idMotif, String Motif) {
        this.idMotif = idMotif;
        this.Motif = Motif;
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

    public static Integer generateID() {
        java.util.Date date = new java.util.Date();
        Long longs = date.getTime();
        Integer id = -longs.intValue();
        return id;
    }

    public void insertAll() {
        try {
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("INSERT INTO motif(IDMOTIF, MOTIF) VALUES(?,?)");
            pre.setInt(1, this.getIdMotif());
            pre.setString(2, this.getMotif());
            pre.executeUpdate();

            con.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de serveur! ou donnée incorrecte");
        }

    }

} //End Class Motif

