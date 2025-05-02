package entity;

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

} //End Class TypeCertificat

