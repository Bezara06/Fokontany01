package entity;

/**
 * ************************************************************************
 * Source File	: TypeCotisation.java Author : Anniella Project name :
 * Fokontany_full* Created : 30/04/2025 Modified : 30/04/2025 Description	:
 * Definition of the class TypeCotisation
 * ************************************************************************
 */
public class TypeCotisation {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idTypeCotisation;
    private java.lang.String type;

    //Attributes Association
    private Cotisation Composer[];

    //Operations
    public TypeCotisation() {
    }

    public TypeCotisation(Integer idTypeCotisation, String type) {
        this.idTypeCotisation = idTypeCotisation;
        this.type = type;
    }

    public TypeCotisation(Integer idTypeCotisation, String type, Cotisation[] Composer) {
        this.idTypeCotisation = idTypeCotisation;
        this.type = type;
        this.Composer = Composer;
    }

//    Getters
    public java.lang.Integer getIdTypeCotisation() {
        return idTypeCotisation;
    }

    public java.lang.String getType() {
        return type;
    }

    public Cotisation[] getComposer() {
        return Composer;
    }

//    Setters
    public void setIdTypeCotisation(java.lang.Integer idTypeCotisation) {
        this.idTypeCotisation = idTypeCotisation;
    }

    public void setType(java.lang.String type) {
        this.type = type;
    }

    public void setComposer(Cotisation[] Composer) {
        this.Composer = Composer;
    }

} //End Class TypeCotisation

