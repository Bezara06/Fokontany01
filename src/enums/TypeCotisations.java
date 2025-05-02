/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 *
 * @author Bezara
 */
public enum TypeCotisations {
    LATSAKEMBOKA,
    TSINJO,
    RENOUVELEMENT;

    public static TypeCotisations getLATSAKEMBOKA() {
        return LATSAKEMBOKA;
    }

    public static TypeCotisations getTSINJO() {
        return TSINJO;
    }

    public static TypeCotisations getRENOUVELEMENT() {
        return RENOUVELEMENT;
    }

    public String getTypeCotisations() {
        switch (this) {
            case LATSAKEMBOKA -> {
                return "Latsakemboka";
            }

            case TSINJO -> {
                return "Tsinjo";
            }
            case RENOUVELEMENT -> {
                return "renouvelement";
            }
            default ->
                throw new AssertionError("Type non definit");
        }
    }
}
