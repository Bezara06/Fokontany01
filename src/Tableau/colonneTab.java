package Tableau;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;

public class colonneTab extends JLabel {

    public colonneTab(String text) {
        super(text);
        setOpaque(true);
        setBackground(Color.white);
        setFont(new Font("sansserif", 1, 14));
        setForeground(new Color(102, 102, 102));
        setBorder(new EmptyBorder(10, 5, 10, 5));

    }
}
