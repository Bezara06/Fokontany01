/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.Objects;

/**
 *
 * @author Bezara
 */
public class Users {

    private long uID;
    private String uName;
    private String uPass;
    private Users user;

    public Users() {
    }

    public long getuID() {
        return uID;
    }

    public void setuID(long uID) {
        this.uID = uID;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getuPass() {
        return uPass;
    }

    public void setuPass(String uPass) {
        this.uPass = uPass;
    }

    public Users getUser() {
        return user;
    }

    public void setUser(Users user) {
        this.user = user;
    }

    public Users(int uID, String uName, String uPass) {
        this.uID = uID;
        this.uName = uName;
        this.uPass = uPass;
    }

    public Users(int uID, String uName, String uPass, Users user) {
        this.uID = uID;
        this.uName = uName;
        this.uPass = uPass;
        this.user = user;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Users other = (Users) obj;
        if (this.uID != other.uID) {
            return false;
        }
        if (!Objects.equals(this.uName, other.uName)) {
            return false;
        }
        return Objects.equals(this.uPass, other.uPass);
    }

}
