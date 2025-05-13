package entity;

import java.sql.SQLException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * ************************************************************************
 * Source File	: TypeCertificat.java Author : Anniella Project name :
 * Fokontany_full* Created : 30/04/2025 Modified : 30/04/2025 Description	:
 * Definition of the class TypeCertificat
 * ************************************************************************
 */
public class TypeCertificat {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idTypeCertificat;
    private java.lang.String TypeCertificat;

    //Attributes Association
    private Certificat posseder[];

    //Operations
    public TypeCertificat() {
    }

    public TypeCertificat(Integer idTypeCertificat) {
        this.idTypeCertificat = idTypeCertificat;
    }

    public TypeCertificat(Integer idTypeCertificat, String TypeCertificat) {
        this.idTypeCertificat = idTypeCertificat;
        this.TypeCertificat = TypeCertificat;
    }

    public TypeCertificat(Integer idTypeCertificat, String TypeCertificat, Certificat[] posseder) {
        this.idTypeCertificat = idTypeCertificat;
        this.TypeCertificat = TypeCertificat;
        this.posseder = posseder;
    }

//    Getters
    public java.lang.Integer getIdTypeCertificat() {
        return idTypeCertificat;
    }

    public java.lang.String getTypeCertificat() {
        return TypeCertificat;
    }

    public Certificat[] getPosseder() {
        return posseder;
    }

//    Setters
    public void setIdTypeCertificat(java.lang.Integer idTypeCertificat) {
        this.idTypeCertificat = idTypeCertificat;
    }

    public void setTypeCertificat(java.lang.String TypeCertificat) {
        this.TypeCertificat = TypeCertificat;
    }

    public void setPosseder(Certificat[] posseder) {
        this.posseder = posseder;
    }

    public void insertAll() {
        java.sql.Connection con;
        try {
            con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("INSERT INTO");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de serveur!");
        }
    }

    public static Integer getLastID() {
        /**
         * SELECT COUNT(idtypecertificat) FROM CERTIFICAT return id's count
         */
        int id = 0;
        try {
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("SELECT COUNT(idtypecertificat) FROM CERTIFICAT ");
            java.sql.ResultSet res = pre.executeQuery();
            while (res.next()) {
                id = res.getInt(1);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de serveur!");
        }
        return id;
    }

} //End Class TypeCertificat

