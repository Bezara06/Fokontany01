/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 *
 * @author Bezara
 */
public enum TypeCertificats {
    RESIDENCE,
    CONSTRUCTION;

    public static TypeCertificats getRESIDENCE() {
        return RESIDENCE;
    }

    public static TypeCertificats getCONSTRUCTION() {
        return CONSTRUCTION;
    }

    public String getTypeCertificat() {
        switch (this) {
            case RESIDENCE -> {
                return "Residence";
            }
            case CONSTRUCTION -> {
                return "Construction";
            }
            default ->
                throw new AssertionError("Type non definit");
        }
    }

}
