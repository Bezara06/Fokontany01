/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Boutton;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

/**
 *
 * @author Bezara
 */
public class ShortCut {

    public static void setShortCut(JComponent parentComposant, JButton boutton, int keyCode, int modifiers) {
        String actionKey = boutton.getText() + "_shortcut";
        InputMap im = boutton.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = boutton.getActionMap();
        im.put(KeyStroke.getKeyStroke(keyCode, modifiers), actionKey);
        am.put(actionKey, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boutton.doClick();
//                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }
        });
    }
}
