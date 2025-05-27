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

    /**
     *
     * @param motDePasse
     * @return String enrypted
     */
    public static String creptPass(String motDePasse) {
        String hashed = BCrypt.hashpw(motDePasse, BCrypt.gensalt());
        return hashed;
    }

    /**
     *
     * @param originPass
     * @param cryptedPass
     * @return true si verified sinon false
     */
    public static boolean isEqual(String originPass, String cryptedPass) {
        return BCrypt.checkpw(originPass, cryptedPass);
    }
//    UserSetting
}
