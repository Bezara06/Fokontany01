/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package Fenetre;

import Boutton.ShortCut;
import entity.CIN;
import entity.Certificat;
import entity.ConnectDb;
import entity.Motif;
import entity.Resident;
import entity.TypeCertificat;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import printer.CertificatGenerator;
import printer.DateTimes;

/**
 *
 * @author Bezara
 */
public class SCertificat extends javax.swing.JPanel {

    /**
     * Creates new form SCertificat
     */
    private static String filePath = "C:\\Users\\Bezara\\Documents\\Fokontany\\Certificat\\";

    public static String getFilePath() {
        return filePath;
    }

    public static void setFilePath(String filePath) {
        SCertificat.filePath = filePath;
    }

    private String fileNname = null;
    private String fullPath;
    private String fullName;
    private DefaultTableModel model;
    private Integer verif = 0;

    private CIN cin = null;
    private Resident residents = null;
    private Certificat certificat = null;
    private Motif mot = null;
    private TypeCertificat typCer = null;

    private static boolean isInt(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void initTable() {
        java.sql.Connection con;
        try {
            con = ConnectDb.OpenCon();
            java.sql.Statement stat = con.createStatement();
            java.sql.ResultSet res = stat.executeQuery("SELECT nom,prenom,numerocin FROM RESIDENT JOIN cin WHERE cin.idresident = resident.idresident");
            while (res.next()) {
                model.addRow(new Object[]{
                    res.getString("nom"),
                    res.getString("prenom"),
                    res.getInt("numerocin")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur du serveur !", "Erreur :-)", JOptionPane.ERROR_MESSAGE);
        }

    }

    public SCertificat() throws SQLException {
        initComponents();
        System.out.println(filePath);

        ShortCut.setShortCut(this, findR, KeyEvent.VK_F, 128);
        ShortCut.setShortCut(this, imprimer, KeyEvent.VK_P, 128);
        ShortCut.setShortCut(this, apercu, KeyEvent.VK_S, 128);
        ShortCut.setShortCut(this, quitter, KeyEvent.VK_Q, 128);

        model = (DefaultTableModel) tableR.getModel();
        initTable();

        tableR.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tableR.getSelectedRow();
                if (row != -1) {
                    regName.setText("");
                    residents = new Resident();
                    residents.setNom((String) tableR.getValueAt(row, 0));
                    residents.setPrenom((String) tableR.getValueAt(row, 1));
                    regName.setText((String) tableR.getValueAt(row, 0) + " " + (String) tableR.getValueAt(row, 1));

                    imprimer.setEnabled(true);
                }
//                super.mouseClicked(e); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
            }

        });

        motif.setText("Motif ...");
        motif.setFont(new Font("roboto", Font.ITALIC, 12));

        motif.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if ("Motif ...".equals(motif.getText().trim())) {
                    motif.setFont(new Font("Segoe", Font.PLAIN, 16));
                    motif.setText("");
                    apercu.setEnabled(true);
                } else {
                    motif.setFont(new Font("Segoe", Font.PLAIN, 16));
                    motif.setText(motif.getText().trim());
                    apercu.setEnabled(true);
                }
//                super.mouseEntered(e); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if ("Motif ...".equals(motif.getText().trim()) || "".equals(motif.getText().trim())) {
                    motif.setFont(new Font("roboto", Font.ITALIC, 12));
                    motif.setText("Motif ...");
                    apercu.setEnabled(false);
                } else {
                    motif.setFont(new Font("Segoe", Font.PLAIN, 16));
                    motif.setText(motif.getText().trim());
                    apercu.setEnabled(true);
                }
//                super.mouseExited(e); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
            }

        });

        montant.setText("Prix ...");
        montant.setFont(new Font("roboto", Font.ITALIC, 12));

        montant.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if ("Prix ...".equals(montant.getText().trim())) {
                    montant.setFont(new Font("Segoe", Font.PLAIN, 16));
                    montant.setText("");
                    apercu.setEnabled(true);
                } else {
                    montant.setFont(new Font("Segoe", Font.PLAIN, 16));
                    montant.setText(montant.getText().trim());
                    apercu.setEnabled(true);
                }
//                super.mouseEntered(e); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if ("Prix ...".equals(montant.getText().trim()) || "".equals(montant.getText().trim())) {
                    montant.setFont(new Font("roboto", Font.ITALIC, 12));
                    montant.setText("Prix ...");
                    apercu.setEnabled(false);
                } else {
                    montant.setFont(new Font("Segoe", Font.PLAIN, 16));
                    montant.setText(montant.getText().trim());
                    apercu.setEnabled(true);
                }
//                super.mouseExited(e); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
            }

        });

        java.sql.Connection con = ConnectDb.OpenCon();
        java.sql.Statement stat = con.createStatement();
        java.sql.ResultSet res = stat.executeQuery("select * from TYpecertificat;");

        while (res.next()) {
            typeC.addItem(res.getString(2));
        }

        con.close();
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
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        typeC = new javax.swing.JComboBox<>();
        montant = new javax.swing.JTextField();
        motif = new javax.swing.JTextField();
        regName = new javax.swing.JTextField();
        findR = new Boutton.Button();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableR = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        papiers = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        quitter = new Boutton.Button();
        imprimer = new Boutton.Button();
        apercu = new Boutton.Button();

        setOpaque(false);

        jPanel1.setOpaque(false);

        jPanel3.setBackground(new java.awt.Color(88, 56, 55));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_list_view_20px.png"))); // NOI18N
        jLabel1.setText("CERTIFICAT");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                .addContainerGap())
        );

        typeC.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        typeC.setToolTipText("<html><i>Type de votre certificat</i></html>");
        typeC.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(0, 51, 51)));

        montant.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        montant.setToolTipText("<html><i>Prix exemple : 1000</i></html>");
        montant.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(0, 51, 51)));

        motif.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(0, 51, 51)));

        regName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        regName.setToolTipText("<html><i>Chercher par nom et prenom <br> ou par numero de CIN</i></html>");

        findR.setBackground(new java.awt.Color(0, 51, 51));
        findR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/3.png"))); // NOI18N
        findR.setToolTipText("<html><i>Effectuer une recherche <br>ou Ctrl + F</i></html>");
        findR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                findRActionPerformed(evt);
            }
        });

        tableR.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nom", "Prenom", "CIN"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tableR.setToolTipText("<html><i>Liste de pesonnes dans residence</i></html>");
        tableR.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tableR.setOpaque(false);
        jScrollPane1.setViewportView(tableR);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(motif, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(montant, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(typeC, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(regName)
                        .addGap(18, 18, 18)
                        .addComponent(findR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(typeC, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(motif, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(montant, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 128, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(findR, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
                    .addComponent(regName))
                .addContainerGap())
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setOpaque(false);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(papiers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(papiers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel4.setOpaque(false);

        quitter.setBackground(new java.awt.Color(153, 51, 0));
        quitter.setForeground(new java.awt.Color(255, 255, 255));
        quitter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/exit.png"))); // NOI18N
        quitter.setText("Quitter");
        quitter.setToolTipText("<html><i>Quitter l'application<br>ou Ctrl + Q</i></html>");
        quitter.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        quitter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                quitterActionPerformed(evt);
            }
        });

        imprimer.setBackground(new java.awt.Color(0, 51, 51));
        imprimer.setForeground(new java.awt.Color(255, 255, 255));
        imprimer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_print_20px.png"))); // NOI18N
        imprimer.setText("Imprimer");
        imprimer.setToolTipText("<html><i>Cliquer pour effetuer une impression apres <br> avoir cliquer le boutton <b>aperçu<b><br>ouRacourchi  Ctrl + P</i></html>");
        imprimer.setDisabledIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_printer_error_20px.png"))); // NOI18N
        imprimer.setEnabled(false);
        imprimer.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        imprimer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                imprimerActionPerformed(evt);
            }
        });

        apercu.setBackground(new java.awt.Color(51, 51, 0));
        apercu.setForeground(new java.awt.Color(255, 255, 255));
        apercu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_save_20px_2.png"))); // NOI18N
        apercu.setText("Enregistrer");
        apercu.setToolTipText("<html><i>Cliquer pour perçuer votre certificat<br>ou Ctrl + S</i></html>");
        apercu.setDisabledIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/icons8_save_close_20px.png"))); // NOI18N
        apercu.setEnabled(false);
        apercu.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        apercu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                apercuActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(imprimer, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(217, 217, 217)
                .addComponent(apercu, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 216, Short.MAX_VALUE)
                .addComponent(quitter, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(imprimer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(apercu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(quitter, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void quitterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_quitterActionPerformed
        // TODO add your handling code here:
        int choix = JOptionPane.showOptionDialog(this, "<html><i>Vous voulez vraiment quitter cette application ?<i></html>", "<html><b>Fermer l'aplication</b></html>", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, new ImageIcon(getClass().getResource("/Icon/icons8_escape_23px.png")), new Object[]{"Oui", "Non"}, "Non");
        if (choix == 0) {
            System.exit(0);
        }
    }//GEN-LAST:event_quitterActionPerformed

    private void imprimerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_imprimerActionPerformed
        try {
            // TODO add your handling code here:

            if ((verif == 0) && (mot != null) && (certificat != null)) {
                /**
                 * Generate certificat
                 */
                CertificatGenerator.openPDF(this.getFilePath() + fileNname);
                mot.insertAll();
                certificat.insertAll();

                verif = certificat.getIdCertificat();
                /**
                 * Delete objectsmot = null; certificat = null;
                 */
                mot = null;
                certificat = null;

            } else {
                CertificatGenerator.openPDF(this.getFilePath() + fileNname);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Fichier n'existe pas!", "Erreur"
                    + "", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_imprimerActionPerformed

    private void apercuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_apercuActionPerformed
        // TODO add your handling code here:
        Integer idTypeCer = typeC.getSelectedIndex() + 1;
        String types = (String) typeC.getSelectedItem();
        String motifs = motif.getText();
        Integer prixs;
        /**
         * file name
         */
        if (residents != null) {
            fileNname = types + DateTimes.getDateTime() + ".pdf";
            fullPath = this.getFilePath() + fileNname;

            if (isInt(montant.getText())) {
                prixs = Integer.parseInt(montant.getText());
                /**
                 * new instance for Certificat, typecertificat and motif
                 */
                typCer = new TypeCertificat(idTypeCer);
                mot = new Motif(Certificat.generateID(), motifs);
                certificat = new Certificat(Certificat.generateID(), prixs, typCer, mot);

                try {
                    int choix = JOptionPane.showOptionDialog(this, "<html><i>Vous voulez vraiment creer fichier nomée <b>" + fileNname
                            + "</b><br>Dans " + this.getFilePath() + " ?<i></html>", "<html><b>Confirmation</b></html>", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, new Object[]{"Oui", "Non"}, "Non");

                    if (choix == 0) {
                        CertificatGenerator.generatePDF(fullPath, types, motifs, prixs, certificat, residents);
                        ImageIcon preview = CertificatGenerator.getPreveiwImage(this.getFilePath() + fileNname);
                        Image form = preview.getImage().getScaledInstance(
                                papiers.getWidth(), papiers.getHeight(), Image.SCALE_SMOOTH
                        );
                        if (preview != null) {
                            papiers.setIcon(new ImageIcon(form));
                        }
                    }

                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Erreur lor de le creation de fichier!", "Erreur"
                            + "", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "<html>Veuillez entrer chifre sur prix !");
            }
        } else {
            JOptionPane.showMessageDialog(this, "<html>Veuillez selectionner une liste <br>de personne dans le tableau!");
        }
    }//GEN-LAST:event_apercuActionPerformed

    private void findRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_findRActionPerformed
        try {
            // TODO add your handling code here:

            final String query = "select  nom,prenom,numerocin from resident join cin where nom regexp ? and prenom regexp ? and cin.idresident = resident.idresident;";
            final String query1 = "select  nom,prenom,numerocin from resident join cin where nom regexp ? and cin.idresident = resident.idresident;";
            final String query2 = "select nom,prenom,numerocin from cin join resident where cin.numerocin regexp ? and resident.idresident = cin.idresident";

            java.sql.Connection con = ConnectDb.OpenCon();
            Scanner scan = null;
            String nom_prenom = regName.getText();

            if (isInt(nom_prenom) == false) {
                ArrayList<String> list = new ArrayList<String>();
                int i = 0;

                list.add(0, null);
                list.add(1, null);

                scan = new Scanner(nom_prenom).useDelimiter(" ");
                while (scan.hasNext()) {
                    list.add(i, scan.next());
                    i++;
                }

                if (list.get(1) != null) {
                    model.setRowCount(0);
                    java.sql.PreparedStatement pre = con.prepareStatement(query);

                    pre.setString(1, list.get(0));
                    pre.setString(2, list.get(1));
                    java.sql.ResultSet res = pre.executeQuery();

                    while (res.next()) {
                        model.addRow(new Object[]{
                            res.getString("NOM"),
                            res.getString("PRENOM"),
                            res.getInt("NUMEROCIN")
                        });
                    }

                    con.close();
                } else {
                    model.setRowCount(0);
                    java.sql.PreparedStatement pre = con.prepareStatement(query1);

                    pre.setString(1, list.get(0));
                    java.sql.ResultSet res = pre.executeQuery();

                    while (res.next()) {
                        model.addRow(new Object[]{
                            res.getString("NOM"),
                            res.getString("PRENOM"),
                            res.getInt("NUMEROCIN")
                        });

                    }

                    con.close();
                }
            } else {
                long numCin = Long.parseLong(regName.getText());
                model.setRowCount(0);
                java.sql.PreparedStatement pre = con.prepareStatement(query2);

                pre.setLong(1, numCin);
                java.sql.ResultSet res = pre.executeQuery();

                while (res.next()) {
                    model.addRow(new Object[]{
                        res.getString("NOM"),
                        res.getString("PRENOM"),
                        res.getInt("numerocin")
                    });
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erreur de serveur!");
        }
    }//GEN-LAST:event_findRActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Boutton.Button apercu;
    private Boutton.Button findR;
    private Boutton.Button imprimer;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField montant;
    private javax.swing.JTextField motif;
    private javax.swing.JLabel papiers;
    private Boutton.Button quitter;
    private javax.swing.JTextField regName;
    private javax.swing.JTable tableR;
    private javax.swing.JComboBox<String> typeC;
    // End of variables declaration//GEN-END:variables
}
