/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Evennement;

import org.springframework.security.crypto.bcrypt.BCrypt;

/**
 *
 * @author Bezara
 */
public class PasswordUtil {

    public static String creptPass(String motDePasse) {
        String hashed = BCrypt.hashpw(motDePasse, BCrypt.gensalt());
        return hashed;
    }

    public static boolean isEqual(String originPass, String cryptedPass) {
        return BCrypt.checkpw(originPass, cryptedPass);
    }
}
