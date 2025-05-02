package entity;


/** ************************************************************************
 * Source File	:  CIN.java
 * Author                   :  RD
 * Project name         :  Fokontany_full* Created                 :  30/04/2025
 * Modified   	:  30/04/2025
 * Description	:  Definition of the class CIN
 ************************************************************************* */

import java.util.*;

public class CIN {
    //Inners Classifiers

    //Attributes
    private Integer numeroCIN;
    private String dateDeDelivrance;

    //Attributes Association
    private Resident Avoir;

    //Operations

    public CIN() {
    }

    public CIN(Integer numeroCIN, String dateDeDelivrance, Resident Avoir) {
        this.numeroCIN = numeroCIN;
        this.dateDeDelivrance = dateDeDelivrance;
        this.Avoir = Avoir;
    }
    
    
//    Getters

    public Integer getNumeroCIN() {
        return numeroCIN;
    }

    public String getDateDeDelivrance() {
        return dateDeDelivrance;
    }

    public Resident getAvoir() {
        return Avoir;
    }
    
    
//    Setters

    public void setNumeroCIN(Integer numeroCIN) {
        this.numeroCIN = numeroCIN;
    }

    public void setDateDeDelivrance(String dateDeDelivrance) {
        this.dateDeDelivrance = dateDeDelivrance;
    }

    public void setAvoir(Resident Avoir) {
        this.Avoir = Avoir;
    }
    
} //End Class CIN

