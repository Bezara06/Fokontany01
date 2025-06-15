package main;

import Composant.Header;
import Composant.Menu;
import Composant.MenuItem;
import Composant.PopupMenu;
import Evennement.EventMenuSelected;
import Evennement.EventShowPopupMenu;
import Evennement.PasswordUtil;
import Fenetre.Adresse;
import Fenetre.Aide;
import Fenetre.Fond;
import Fenetre.ListeCertificat;
import Fenetre.ListeCotisation;
import Fenetre.ListeResident;
import Fenetre.Login;
import Fenetre.Racourchi;
import Fenetre.SCertificat;
import Fenetre.SCotisation;
import Fenetre.SaisieParent;
import Fenetre.UserSetting;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.extras.FlatAnimatedLafChange;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import entity.Users;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import net.miginfocom.swing.MigLayout;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTarget;
import org.jdesktop.animation.timing.TimingTargetAdapter;

public class Main extends javax.swing.JFrame {

    public static Users getActiveUser() {
        return activeUser;
    }

    private MigLayout layout;
    private Menu menu;
    private Header header;
    private Fond main;
    private Animator animator;
    private JFileChooser fileChoser = null;
    private String uSession = null;
    private String uPassWord = null;
    private Long uID = null;
    private static Users activeUser;
    private List<Color> colorList = new ArrayList<>();
    int i = 0;

    /**
     * Fichier de configuration certificat
     */
    private static final String CONFIG_CERTIFICAT = "config.properties";
    /**
     * Fichier de config recu
     */
    private static final String CONFIG_RECU = "configs.properties";

    /**
     * test public methode changement du private en public
     */
    private boolean theme = true;

    private Login login;

    /*    private SaisieParent sp;
    private Adresse adresse;
    private SCotisation sCoti;
    private SCertificat sCerti;
    private Aide aide;
    private Racourchi rac;
    private Setting setting;*/
    public Main() throws SQLException {
        initComponents();
        init();
        setIcon();
        center();

    }

//    icons8_Joomla_96px icons8_DOT_96px
    /**
     * Fonction pour changer l'icon de notre app
     */
    private void setIcon() {
        Image icon = new ImageIcon(getClass().getResource("/Icon/icons8_Joomla_96px.png")).getImage();
        this.setIconImage(icon);
    }

//    Centrer notre application au moment de demarrage
    private void center() {
        Dimension ecran = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension appSize = getSize();
        int x = (ecran.width - appSize.width) / 2;
        int y = (ecran.height - appSize.height) / 2;
        setLocation(x, y);
    }

    /**
     *
     * @param path
     * @param fileName
     */
    public void saveDirectory(String path, String fileName) {
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            Properties props = new Properties();
            props.setProperty("defaultDir", path);
            try {
                props.store(fos, "User Preferences");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        }
    }

    /**
     *
     * @param fileName
     * @return String file directory
     */
    public String loadDirectory(String fileName) {
        FileInputStream fis = null;
        try {
            Properties props = new Properties();
            fis = new FileInputStream(fileName);
            try {
                props.load(fis);
            } catch (IOException ex) {
            }
            return props.getProperty("defaultDir", System.getProperty("user.home") + "\\");
        } catch (FileNotFoundException ex) {
            return System.getProperty("user.home") + "\\";
        }
    }

    /**
     * initialiser app's composant
     */
    private void init() {
        /**
         * Set the default path as user preference pour certificat
         */
        SCertificat.setFilePath(loadDirectory(CONFIG_CERTIFICAT));
        /**
         * Set the default path as user preference pour recu
         */
        SCotisation.setFilePath(loadDirectory(CONFIG_RECU));
        try {
            layout = new MigLayout("fill", "0[]0[100%, fill]0", "0[fill, top]0");
            bg.setLayout(layout);
            menu = new Menu();
            header = new Header();
            main = new Fond();
            login = new Login();

            /*    sp = new SaisieParent();
            adresse = new Adresse();
            sCoti = new SCotisation();
            sCerti = new SCertificat();
            aide = new Aide();
            rac = new Racourchi();

            sCerti.setFilePath(loadDirectory());*/
            menu.addEvent(new EventMenuSelected() {
                @Override
                public void menuSelected(int menuIndex, int subMenuIndex) {
                    System.out.println("Menu Index : " + menuIndex + " SubMenu Index " + subMenuIndex);
                    //menu et sous menu select
                    if (menuIndex == 0) {
                        if (subMenuIndex == 0) {
                            main.showForm(new ListeResident());
                        } else if (subMenuIndex == 1) {
                            main.showForm(new ListeCotisation());
                        } else if (subMenuIndex == 2) {
                            main.showForm(new ListeCertificat());
                        }
                    }
                    if (menuIndex == 1) {//menu debut-1
                        if (subMenuIndex == 0) {
                            try {
                                main.showForm(new SaisieParent());
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(main, "Serveur déconnecté");
                            }

                        } else if (subMenuIndex == 1) {
                            try {
                                main.showForm(new Adresse());
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(main, "Serveur déconnecté");
                            }

                        } else if (subMenuIndex == 2) {
                            try {
                                main.showForm(new SCotisation());
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(main, "Serveur déconnecté");
                            }

                        }
                    }

                    if (menuIndex == 2) {
                        if (subMenuIndex == 0) {
                            try {
                                main.showForm(new SCertificat());
                            } catch (SQLException ex) {
                                JOptionPane.showMessageDialog(main, "Serveur déconnecté");
                            }

                        } else if (subMenuIndex == 1) {

                        } else if (subMenuIndex == 2) {

                        }
                    }

                    if (menuIndex == 3) {
                        if (subMenuIndex == 0) {
                            fileChoser = new JFileChooser(loadDirectory(CONFIG_CERTIFICAT));
                            fileChoser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                            fileChoser.setDialogTitle("Choir un fichier !");
                            int result = fileChoser.showSaveDialog(main);

                            if (result == JFileChooser.APPROVE_OPTION) {
                                saveDirectory(fileChoser.getSelectedFile().getPath() + "\\", CONFIG_CERTIFICAT);
                                SCertificat.setFilePath(loadDirectory(CONFIG_CERTIFICAT));
                            }
//
                        } else if (subMenuIndex == 1) {
                            fileChoser = new JFileChooser(loadDirectory(CONFIG_RECU));
                            fileChoser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                            fileChoser.setDialogTitle("Choir un fichier !");
                            int result = fileChoser.showSaveDialog(main);

                            if (result == JFileChooser.APPROVE_OPTION) {
                                System.out.println(fileChoser.getSelectedFile().getPath());
                                saveDirectory(fileChoser.getSelectedFile().getPath() + "\\", CONFIG_RECU);
                                SCotisation.setFilePath(loadDirectory(CONFIG_RECU));
                            }
                        } else if (subMenuIndex == 2) {
                            main.showForm(new UserSetting());
                            UserSetting.setTextUN(uSession);
                        }
                    }
                    if (menuIndex == 4) {
                        if (subMenuIndex == 0) {

                        } else if (subMenuIndex == 1) {
                        }
                    }
                    if (menuIndex == 5) {
                        if (subMenuIndex == 0) {
                            main.showForm(new Aide());
                        } else if (subMenuIndex == 1) {
                            main.showForm(new Racourchi());
                        }
                    }

                    if (menuIndex == 6) {
                        String wrong = "";
                        if (subMenuIndex == 0) {
                            String choix = null;

                            do {
                                choix = JOptionPane.showInputDialog(main, "<html><span style=\"color: red;\">" + wrong + "</span><br>Entrer votre mot de passe</html>", "Application vérrouillée", JOptionPane.QUESTION_MESSAGE);
                                wrong = "Mot de passe incorrecte";
                            } while (choix == null || PasswordUtil.isEqual(choix, activeUser.getuPass()) == false);
                            wrong = "";
                        } else if (subMenuIndex == 1) {
                            main.showForm(new Racourchi());
                        }
                    }
                }
            });

//condition et quelque mettre en avant la fenetre dans showForm au main
            colorList.add(new Color(51, 51, 51));
            colorList.add(new Color(15, 42, 61));
            colorList.add(new Color(71, 71, 71));
            colorList.add(new Color(40, 40, 40));
            colorList.add(new Color(255, 255, 255));

            menu.addchangeSombrethemeEvent((ActionEvent e) -> {
                EventQueue.invokeLater(() -> {
                    FlatAnimatedLafChange.showSnapshot();
                    if (!colorList.get(i).equals(new Color(255, 255, 255))) {
                        FlatMacDarkLaf.setup();
                    } else {
                        FlatMacLightLaf.setup();
                    }
                    FlatLaf.updateUI();

                    FlatAnimatedLafChange.hideSnapshotWithAnimation();
                    bg.setBackground(colorList.get(i));
                    i++;
                    if (i == colorList.size()) {
                        i = 0;
                    }
                });
            });
//            menu.addchangeLightthemeEvent((ActionEvent e) -> {
//                EventQueue.invokeLater(() -> {
//                    FlatAnimatedLafChange.showSnapshot();
//                    FlatMacLightLaf.setup();
//                    FlatLaf.updateUI();
//
//                    FlatAnimatedLafChange.hideSnapshotWithAnimation();
//                    bg.setBackground(new java.awt.Color(255, 255, 255));
//                });
//            });

            /* header.addAcceuilEvent((ActionEvent e) -> {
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
});
             */
//boutton heADER CLASS
// Span Y 2cell
            menu.initMenuItem();
            menu.setEnableMenu(false);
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
                menu.setVisible(true);
                menu.setEnableMenu(true);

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

                activeUser = Login.getUsers();

                uSession = Login.getUsers().getuName();
                uPassWord = Login.getUsers().getuPass();
                uID = Login.getUsers().getuID();

                System.out.println(uID + uSession + uPassWord);
                try {
                    main.showForm(new SaisieParent());
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(Main.this, "Serveur déconnecté");
                }
            });
//            login = null;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Serveur déconnecté");
            System.exit(0);
        }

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
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    new Main().setVisible(true);
                } catch (SQLException ex) {
                    Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    // End of variables declaration//GEN-END:variables
}
