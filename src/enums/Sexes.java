/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package enums;

/**
 *
 * @author Bezara
 */
public enum Sexes {
    MASCULIN,
    FEMININ;

    public static Sexes getMASCULIN() {
        return MASCULIN;
    }

    public static Sexes getFEMININ() {
        return FEMININ;
    }

    public String getSexes() {
        switch (this) {
            case MASCULIN -> {
                return "Masculin";
            }
            case FEMININ -> {
                return "Feminin";
            }
            default ->
                throw new AssertionError("Type non definit");
        }
    }
}
