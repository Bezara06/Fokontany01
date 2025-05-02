package entity;

/**
 * ************************************************************************
 * Source File	: Parent.java Author : RD Project name : Fokontany_full* Created
 * : 30/04/2025 Modified : 30/04/2025 Description	: Definition of the class
 * Parent
 * ************************************************************************
 */
public class Parent {
    //Inners Classifiers

    //Attributes
    private java.lang.Integer idParent;

    //Attributes Association
    private Resident enfant[];

    private PERE Parent[];

    private MERE Parent_2[];

    //Operations
    public Parent() {
    }

    public Parent(Integer idParent, Resident[] enfant, PERE[] Parent, MERE[] Parent_2) {
        this.idParent = idParent;
        this.enfant = enfant;
        this.Parent = Parent;
        this.Parent_2 = Parent_2;
    }

//    Getters
    public java.lang.Integer getIdParent() {
        return idParent;
    }

    public Resident[] getEnfant() {
        return enfant;
    }

    public PERE[] getParent() {
        return Parent;
    }

    public MERE[] getParent_2() {
        return Parent_2;
    }

//    Setters
    public void setIdParent(java.lang.Integer idParent) {
        this.idParent = idParent;
    }

    public void setEnfant(Resident[] enfant) {
        this.enfant = enfant;
    }

    public void setParent(PERE[] Parent) {
        this.Parent = Parent;
    }

    public void setParent_2(MERE[] Parent_2) {
        this.Parent_2 = Parent_2;
    }

} //End Class Parent

