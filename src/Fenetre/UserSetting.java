/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Fenetre;

import Boutton.ShortCut;
import Evennement.PasswordUtil;
import entity.ConnectDb;
import entity.Users;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.SQLException;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import main.Main;
import printer.IDGenerator;

/**
 *
 * @author Bezara
 */
public class UserSetting extends javax.swing.JPanel {

    private static Users user = null;
    private static final Users activeUser = Main.getActiveUser();
    private static String uNewName = null;
    private static String uNewPassword = null;
    private static String uOldPassword = null;
    private boolean isNewUser = true;
    private boolean isUpdateName = true;
    private boolean isUpdatePass = false;
    private boolean isUpdateAll = false;
    private String uNameTMP = "default";

    /**
     * Creates new form UserSetting
     */
    public UserSetting() {
        initComponents();
        newPass.setVisible(false);
        newPassLabel.setVisible(false);

        ShortCut.setShortCut(this, uSaveUpdate, 65, 128);
        ShortCut.setShortCut(this, button1, 88, 128);

        newUser.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                int index = newUser.getSelectedIndex();
                if (index == 0) {
                    updateUser.setEnabled(true);
                    oldPassLabel.setText("Mot de passe actuelle");

                    isNewUser = false;
                } else {
                    uNameLabel.setEnabled(true);
                    uNameField.setEnabled(true);
                    updateUser.setEnabled(false);
                    oldPassLabel.setText("Mot de passe");

                    newPass.setVisible(false);
                    newPassLabel.setVisible(false);

                    isNewUser = true;
                    uNewName = uNameField.getText();
                    uOldPassword = PasswordUtil.creptPass(new String(oldPassField.getPassword()));

                    user = new Users(IDGenerator.getID(), uNewName, uOldPassword);
                }
//                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }

        });

        updateUser.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                int index = updateUser.getSelectedIndex();
                if (index == 0) {
                    uNameLabel.setEnabled(true);
                    uNameField.setEnabled(true);

                    newPass.setVisible(false);
                    newPassLabel.setVisible(false);
                    isUpdateName = true;
                    isUpdatePass = false;
                    isUpdateAll = false;

                } else if (index == 1) {
                    newPass.setVisible(true);
                    newPassLabel.setVisible(true);

                    uNameLabel.setEnabled(false);
                    uNameField.setEnabled(false);
                    isUpdatePass = true;
                    isUpdateAll = false;
                    isUpdateName = false;

                } else {
                    uNameLabel.setEnabled(true);
                    uNameField.setEnabled(true);

                    newPass.setVisible(true);
                    newPassLabel.setVisible(true);
                    isUpdateAll = true;
                    isUpdateName = false;
                    isUpdatePass = false;
                }
            }
        });
    }

    /**
     * set text into user name field
     *
     * @param userName
     */
    public static void setTextUN(String userName) {
        UserSetting.uNameField.setText(userName);
    }

    /**
     * Save new Users, if user is null, action will be failled
     *
     * @param users
     */
    public static void saveNewUser(Users users) {
        try {
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("INSERT INTO USER(uID,uName,uPass) VALUES(?,?,?)");
            pre.setLong(1, users.getuID());
            pre.setString(2, users.getuName());
            pre.setString(3, users.getuPass());
            pre.executeUpdate();
            JOptionPane.showMessageDialog(new JLabel(""), "<html><i>Utilisateur crée <br> et enregistré avec succès !</i></html>");
            System.out.println("User saved");
        } catch (SQLException ex) {
//            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de sarveur !");
        } finally {
            try {
                ConnectDb.closeCon();
            } catch (SQLException ex) {
//                Logger.getLogger(UserSetting.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }

    /**
     * Update user name with given name as Ssecond parameter
     *
     * @param users
     * @param userName
     */
    public static void updateUserName(Users users, String userName) {
        try {
            users.getuPass();
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("UPDATE USER SET uName = ? WHERE uName LIKE(?)");
            pre.setString(1, userName);
            pre.setString(2, users.getuName());
            pre.executeUpdate();
            JOptionPane.showMessageDialog(new JLabel(""), "<html><i>Votre nom à été odifiée <br> et enregistré avec succès !</i></html>");
            System.out.println("User name saved");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de sarveur !");
        } finally {
            try {
                ConnectDb.closeCon();
            } catch (SQLException ex) {
//                Logger.getLogger(UserSetting.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    /**
     * Update user's password
     *
     * @param users
     * @param newPassword
     */
    public static void updateUserPassword(Users users, String newPassword) {
        try {

            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("UPDATE USER SET uPass = ? WHERE uName LIKE(?)");
            pre.setString(1, PasswordUtil.creptPass(newPassword));
            pre.setString(2, users.getuName());
            pre.executeUpdate();
            JOptionPane.showMessageDialog(new JLabel(""), "<html><i>Votre mot de passe à été modifiée <br> et enregistré avec succès !</i></html>");
            System.out.println("User password saved");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de sarveur !");
        } finally {
            try {
                ConnectDb.closeCon();
            } catch (SQLException ex) {
//                Logger.getLogger(UserSetting.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    /**
     * Update user with given new name and password
     *
     * @param users
     * @param newName
     * @param newPassword
     */
    public static void updateUser(Users users, String newName, String newPassword) {
        try {
//            users.getuPass();
            java.sql.Connection con = ConnectDb.OpenCon();
            java.sql.PreparedStatement pre = con.prepareStatement("UPDATE USER SET uName = ? , uPass = ? WHERE uName LIKE(?)");
            pre.setString(1, newName);
            pre.setString(2, PasswordUtil.creptPass(newPassword));
            pre.setString(3, users.getuName());
            pre.executeUpdate();
            JOptionPane.showMessageDialog(new JLabel(""), "<html><i>Votre nom et mot de passe ont été modifiés <br> et enregistré avec succès !</i></html>");
            System.out.println("User info saved");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(new JLabel(""), "Erreur de sarveur !");
        } finally {
            try {
                ConnectDb.closeCon();
            } catch (SQLException ex) {
//                Logger.getLogger(UserSetting.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        uSaveUpdate = new Boutton.Button();
        button1 = new Boutton.Button();
        jPanel3 = new javax.swing.JPanel();
        newUser = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        updateUser = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel5 = new javax.swing.JPanel();
        uNameLabel = new javax.swing.JLabel();
        oldPassLabel = new javax.swing.JLabel();
        uNameField = new javax.swing.JTextField();
        newPassLabel = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        oldPassField = new javax.swing.JPasswordField();
        newPass = new javax.swing.JPasswordField();

        setBackground(new java.awt.Color(71, 71, 71));

        jPanel1.setBackground(new java.awt.Color(88, 56, 55));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_User_Shield_23px.png"))); // NOI18N
        jLabel1.setText("Panneau de configuration d'utilisateur");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 703, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel2.setOpaque(false);

        uSaveUpdate.setBackground(new java.awt.Color(0, 51, 51));
        uSaveUpdate.setForeground(new java.awt.Color(255, 255, 255));
        uSaveUpdate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_edit_file_24px_1.png"))); // NOI18N
        uSaveUpdate.setText("Appliquer");
        uSaveUpdate.setToolTipText("<html>Appliquer votre modification <span style=\"color: green;\">Ctrl + A</span></html>");
        uSaveUpdate.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        uSaveUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uSaveUpdateActionPerformed(evt);
            }
        });

        button1.setBackground(new java.awt.Color(153, 51, 0));
        button1.setForeground(new java.awt.Color(255, 255, 255));
        button1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_no_23px.png"))); // NOI18N
        button1.setText("Annuler");
        button1.setToolTipText("<html>Annuler votre modification <span style=\"color: red;\"> Ctrl + X</span></html>");
        button1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        button1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(uSaveUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(uSaveUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel3.setOpaque(false);

        newUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        newUser.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Non", "Oui" }));
        newUser.setSelectedIndex(1);
        newUser.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Votre choix");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_Add_User_Male_21px.png"))); // NOI18N
        jLabel4.setText("Créer nouveau utilisateur ?");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_edit_account_23px.png"))); // NOI18N
        jLabel5.setText("Modifier votre ");

        updateUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        updateUser.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nom", "Mot de passe", "Les deux" }));
        updateUser.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        updateUser.setEnabled(false);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(updateUser, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(newUser, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(newUser, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(updateUser, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel4.setOpaque(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Votre informations");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("<html><b>Note important :</b><p>Avant de modifier votre nom ou mot de passe, tout les utilisateurs de cette logiciel doit comporte son nom distict aux autres utilisateurs. Si le nom choisi existe, il est conseiller de chercher un autre nom. Merci !</p></html>");

        jScrollPane1.setBackground(new java.awt.Color(71, 71, 71));
        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel5.setBackground(new java.awt.Color(71, 71, 71));

        uNameLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        uNameLabel.setForeground(new java.awt.Color(255, 255, 255));
        uNameLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_name_tag_woman_23px.png"))); // NOI18N
        uNameLabel.setText("Votre nom");
        uNameLabel.setDisabledIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_no_23px.png"))); // NOI18N

        oldPassLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        oldPassLabel.setForeground(new java.awt.Color(255, 255, 255));
        oldPassLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/lock2.png"))); // NOI18N
        oldPassLabel.setText("Votre mot de passe");

        uNameField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        uNameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uNameFieldActionPerformed(evt);
            }
        });

        newPassLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        newPassLabel.setForeground(new java.awt.Color(255, 255, 255));
        newPassLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_password_23px.png"))); // NOI18N
        newPassLabel.setText("Nouveau mot de passe");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("<html>Tsy tsara raha irery ny lehilahy</html>");

        oldPassField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        newPass.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel10)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(newPassLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(oldPassLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(uNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(uNameField, javax.swing.GroupLayout.DEFAULT_SIZE, 252, Short.MAX_VALUE)
                            .addComponent(oldPassField)
                            .addComponent(newPass))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(uNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(uNameField, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(oldPassField)
                    .addComponent(oldPassLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(newPassLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addComponent(newPass))
                .addGap(18, 18, 18)
                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 96, Short.MAX_VALUE)
                .addContainerGap())
        );

        jScrollPane1.setViewportView(jPanel5);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void uNameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uNameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_uNameFieldActionPerformed

    private void uSaveUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uSaveUpdateActionPerformed
        // TODO add your handling code here:
        uNewName = uNameField.getText();
        uOldPassword = new String(oldPassField.getPassword());
        uNewPassword = new String(newPass.getPassword());

        if (isNewUser == true) {

            user = new Users(IDGenerator.getID(), uNewName, PasswordUtil.creptPass(uOldPassword));

            if (user.getuName() == null) {
                user.setuName("default");
                uNameTMP = "default";
            }

            if ((!user.getuName().equalsIgnoreCase(activeUser.getuName())) && (!uNameField.getText().trim().isBlank()) && (!uNameTMP.equalsIgnoreCase(user.getuName()))) {
                saveNewUser(user);
                uNameTMP = user.getuName();
                user = null;

            } else {
                JOptionPane.showMessageDialog(uNameLabel, "<html><i>Cette utilisateur Existe! <br> ou <br> champ(s) non complet!</i></html>");
            }

        } else if (isUpdateName == true) {
            if (PasswordUtil.isEqual(uOldPassword, activeUser.getuPass()) == true) {
                updateUserName(activeUser, uNewName);
            } else {
                JOptionPane.showMessageDialog(uNameLabel, "Mot de passe incorrecte!");
            }
        } else if (isUpdatePass == true) {
            if (PasswordUtil.isEqual(uOldPassword, activeUser.getuPass()) == true) {
                updateUserPassword(activeUser, uNewPassword);
            } else {
                JOptionPane.showMessageDialog(uNameLabel, "Mot de passe incorrecte!");
            }
        } else if (isUpdateAll == true) {
            if (PasswordUtil.isEqual(uOldPassword, activeUser.getuPass()) == true) {
                updateUser(activeUser, uNewName, uNewPassword);
            } else {
                JOptionPane.showMessageDialog(uNameLabel, "Mot de passe incorrecte!");
            }
        }
    }//GEN-LAST:event_uSaveUpdateActionPerformed

    private void button1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button1ActionPerformed
        // TODO add your handling code here:
        user = null;
        oldPassField.setText("");
        newPass.setText("");
        updateUser.setEnabled(false);
        isNewUser = true;
        isUpdateName = true;
        isUpdatePass = false;
        isUpdateAll = false;
    }//GEN-LAST:event_button1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Boutton.Button button1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPasswordField newPass;
    private javax.swing.JLabel newPassLabel;
    private javax.swing.JComboBox<String> newUser;
    private javax.swing.JPasswordField oldPassField;
    private javax.swing.JLabel oldPassLabel;
    private static javax.swing.JTextField uNameField;
    private javax.swing.JLabel uNameLabel;
    private Boutton.Button uSaveUpdate;
    private javax.swing.JComboBox<String> updateUser;
    // End of variables declaration//GEN-END:variables
}
