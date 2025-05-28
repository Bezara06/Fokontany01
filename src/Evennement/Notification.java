/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Evennement;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

/**
 *
 * @author Bezara
 */
public class Notification extends JDialog {

    private final int duration;
    private Timer animationTimer;
    private int yPosition;
    private final int animationStep = 5;
    private final int finalY;

    public Notification(JFrame parent, String message, int duration) {
        super(parent, false); // Non-modal
        this.duration = duration;
        setUndecorated(true);
        setSize(300, 60);

        // Position above the parent window, animated down to visible location
        int centerX = parent.getX() + (parent.getWidth() - getWidth()) / 2;
        finalY = parent.getY() + 50;
        yPosition = parent.getY() - getHeight();
//        setLocation(centerX, yPosition);
        center();

        // Transparent background
        setBackground(new Color(0, 0, 0, 0));

        // Custom content pane with paintComponent for design
        setContentPane(new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(88, 56, 55, 220));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
        });

        JLabel label = new JLabel(message, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(label, BorderLayout.CENTER);

        animateInAndOut();
    }

    private void animateInAndOut() {
        setVisible(true);

        // Slide down animation
        animationTimer = new Timer(10, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                yPosition += animationStep;
                if (yPosition >= finalY) {
                    yPosition = finalY;
                    setLocation(getX(), yPosition);
                    animationTimer.stop();

                    // Start timer to hold the popup visible
                    new Timer(duration, new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            animateOut();
                        }
                    }) {
                        {
                            setRepeats(false);
                            start();
                        }
                    };
                } else {
                    setLocation(getX(), yPosition);
                }
            }
        });
        animationTimer.start();
    }

    private void animateOut() {
        animationTimer = new Timer(10, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                yPosition -= animationStep;
                if (yPosition <= getY() - getHeight()) {
                    animationTimer.stop();
                    setVisible(false);
                    dispose();
                } else {
                    setLocation(getX(), yPosition);
                }
            }
        });
        animationTimer.start();
    }

    public static void showPopup(JFrame parent, String message, int duration) {
        Notification popup = new Notification(parent, message, duration);
    }

    private void center() {
        Dimension ecran = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension appSize = getSize();
        int x = (ecran.width - appSize.width) / 2;
        int y = (ecran.height - appSize.height) / 2;
        setLocation(x, 0);
    }
}
