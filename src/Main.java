
import Composant.Header;
import Composant.Menu;
import Composant.MenuItem;
import Composant.PopupMenu;
import Evennement.EventMenuSelected;
import Evennement.EventShowPopupMenu;
import Fenetre.Adresse;
import Fenetre.Fond;
import Fenetre.Login;
import Fenetre.SCertificat;
import Fenetre.SCotisation;
import Fenetre.SaisieParent;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.extras.FlatAnimatedLafChange;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;

public class Main extends javax.swing.JFrame {

    private MigLayout layout;
    private Menu menu;
    private Header header;
    private Fond main;
    private Animator animator;

    /**
     * test public methode changement du private en public
     */
    private boolean theme = true;
    private SaisieParent sp;

    public Main() throws SQLException {
        initComponents();
        init();
        setIcon();
    }

    private void setIcon() {
        Image icon = new ImageIcon(getClass().getResource("/Icon/icons8_Joomla_96px.png")).getImage();
        this.setIconImage(icon);
    }

    /*  private void changeMode(boolean dark) {
        if (FlatLaf.isLafDark() != dark) {
            if (dark) {
                EventQueue.invokeLater(() -> {
                    FlatAnimatedLafChange.showSnapshot();
                    FlatMacDarkLaf.setup();
                    FlatLaf.updateUI();
                    //checkStyle();
                    FlatAnimatedLafChange.hideSnapshotWithAnimation();
                });
            } else {
                EventQueue.invokeLater(() -> {
                    FlatAnimatedLafChange.showSnapshot();
                    FlatMacLightLaf.setup();
                    FlatLaf.updateUI();
                   // checkStyle();
                    FlatAnimatedLafChange.hideSnapshotWithAnimation();
                });
            }
        }
    }*/
    private void init() throws SQLException {

        layout = new MigLayout("fill", "0[]0[100%, fill]0", "0[fill, top]0");
        bg.setLayout(layout);
        menu = new Menu();
        header = new Header();
        main = new Fond();
        Login login = new Login();

        menu.addEvent(new EventMenuSelected() {
            @Override
            public void menuSelected(int menuIndex, int subMenuIndex) {
                System.out.println("Menu Index : " + menuIndex + " SubMenu Index " + subMenuIndex);
                //menu et sous menu select
                if (menuIndex == 1) {//menu debut-1
                    if (subMenuIndex == 0) {
                        try {
                            main.showForm(new SaisieParent());
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(bg, "Erreur de serveur!");
                        }
                    } else if (subMenuIndex == 1) {
                        try {
                            main.showForm(new Adresse());
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(bg, "Erreur de serveur!");
                        }
                    } else if (subMenuIndex == 2) {
                        try {
                            main.showForm(new SCotisation());
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(bg, "Erreur de serveur!");
                        }
                    }
                }

                if (menuIndex == 2) {
                    if (subMenuIndex == 0) {
                        try {
                            main.showForm(new SCertificat());
                        } catch (SQLException ex) {
                            JOptionPane.showMessageDialog(bg, "Erreur de serveur!");
                        }
                    } else if (subMenuIndex == 1) {

                    } else if (subMenuIndex == 2) {

                    }
                }

                if (menuIndex == 3) {
                    if (subMenuIndex == 0) {

                    } else if (subMenuIndex == 1) {

                    } else if (subMenuIndex == 2) {

                    }
                }
            }
        });

//condition et quelque mettre en avant la fenetre dans showForm au main
        menu.addchangeSombrethemeEvent((ActionEvent e) -> {
            EventQueue.invokeLater(() -> {
                FlatAnimatedLafChange.showSnapshot();
                FlatMacDarkLaf.setup();
                FlatLaf.updateUI();
//                TableGradientCell g2 = new TableGradientCell();

                FlatAnimatedLafChange.hideSnapshotWithAnimation();
                bg.setBackground(new java.awt.Color(51, 51, 51));
            });
        });
        menu.addchangeLightthemeEvent((ActionEvent e) -> {
            EventQueue.invokeLater(() -> {
                FlatAnimatedLafChange.showSnapshot();
                FlatMacLightLaf.setup();
                FlatLaf.updateUI();

                FlatAnimatedLafChange.hideSnapshotWithAnimation();
                bg.setBackground(new java.awt.Color(255, 255, 255));
            });
        });

        /*        header.addAcceuilEvent((ActionEvent e) -> {
            main.showForm(new Affichage());
        });

        header.addSaisieEvent((ActionEvent e) -> {
            main.showForm(new saisie_info_enfant());
        });

        header.addConsultEvent((ActionEvent e) -> {
            main.showForm(new Consult_ensemble());
            theme = false;
        });

        header.addModifEvent((ActionEvent e) -> {
            try {
                main.showForm(new Mod_enfant());
            } catch (SQLException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }
        });*/
        //boutton heADER CLASS
        menu.addEventShowPopup(new EventShowPopupMenu() {
            @Override
            public void showPopup(Component com) {
                MenuItem item = (MenuItem) com;
                PopupMenu popup = new PopupMenu(Main.this, item.getIndex(), item.getEventSelected(), item.getMenu().getSubMenu());
                int x = Main.this.getX() + 52;
                int y = Main.this.getY() + com.getY() + 86;
                popup.setLocation(x, y);
                popup.setVisible(true);
            }
        });

        // Span Y 2cell
        bg.add(menu, "w 230!, spany 2");
//       bg.add(header, "h 50!, wrap");
        bg.add(main, "w 100%, h 100%");
        TimingTarget target = new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                double width;
                if (menu.isShowMenu()) {
                    width = 60 + (170 * (1f - fraction));
                } else {
                    width = 60 + (170 * fraction);
                }
                layout.setComponentConstraints(menu, "w " + width + "!, spany2");
                menu.revalidate();
            }

            @Override
            public void end() {
                menu.setShowMenu(!menu.isShowMenu());
                menu.setEnableMenu(true);
            }

        };
        animator = new Animator(500, target);
        animator.setResolution(0);
        animator.setDeceleration(0.5f);
        animator.setAcceleration(0.5f);
        menu.addMenuEvent((ActionEvent ae) -> {
            if (!animator.isRunning()) {
                animator.start();
            }
            menu.setEnableMenu(false);
            if (menu.isShowMenu()) {
                menu.hideallMenu();
            }
        });
        main.showForm(login);
        login.setIsTrue(() -> {
            menu.initMenuItem();
            menu.setVisible(true);
            try {
                main.showForm(new SaisieParent());
            } catch (SQLException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("FOKONTANY AMBALAMASASY");
        setBackground(new java.awt.Color(255, 255, 255));

        bg.setBackground(new java.awt.Color(255, 255, 255));
        bg.setMinimumSize(new java.awt.Dimension(620, 456));

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 946, Short.MAX_VALUE)
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 532, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) throws SQLException {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
        
        
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Main.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        //</editor-fold>
        FlatMacLightLaf.setup();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            try {
                new Main().setVisible(true);
            } catch (SQLException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    // End of variables declaration//GEN-END:variables
}
