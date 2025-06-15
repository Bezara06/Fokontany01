/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printer;

/**
 *
 * @author Bezara
 */
public class IDGenerator {

    public static Integer getID() {
        java.util.Date date = new java.util.Date();
        Long longs = date.getTime();
        Integer id = Math.abs(longs.intValue());
        return id;
    }
}
