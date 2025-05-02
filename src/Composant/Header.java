package Composant;

import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class Header extends javax.swing.JPanel {

    public Header() {
        initComponents();

        search.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                System.out.println("insert");
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
                System.out.println("remove");
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                //hein
                System.out.println("Update");
            }

        });

    }
//////////////////////////////////////////////////////////////////////////
//fonction boutton

    public void addAcceuilEvent(ActionListener event) {
        acc.addActionListener(event);
    }

    public void addSearchEvent(DocumentListener doc) {
        search.getDocument().addDocumentListener(doc);
    }

    public void addSaisieEvent(ActionListener event) {
        saisie.addActionListener(event);
    }

    public void addModifEvent(ActionListener event) {
        modifier.addActionListener(event);
    }

    public void addConsultEvent(ActionListener event) {
        consulter.addActionListener(event);
    }
//////////////////////////////////////////////////////////////////////////

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popupMenu1 = new java.awt.PopupMenu();
        popupMenu2 = new java.awt.PopupMenu();
        search = new javax.swing.JTextField();
        Recherche = new Boutton.Button();
        acc = new Boutton.Button();
        saisie = new Boutton.Button();
        consulter = new Boutton.Button();
        modifier = new Boutton.Button();

        popupMenu1.setLabel("popupMenu1");

        popupMenu2.setLabel("popupMenu2");

        setBackground(new java.awt.Color(93, 58, 196));

        search.setBackground(new java.awt.Color(93, 58, 196));
        search.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        search.setForeground(new java.awt.Color(203, 202, 202));
        search.setAutoscrolls(false);
        search.setBorder(null);
        search.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        search.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                searchFocusGained(evt);
            }
        });

        Recherche.setBackground(new java.awt.Color(93, 58, 196));
        Recherche.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/3.png"))); // NOI18N

        acc.setBackground(new java.awt.Color(93, 58, 196));
        acc.setBorder(null);
        acc.setForeground(new java.awt.Color(255, 255, 255));
        acc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/7.png"))); // NOI18N
        acc.setText("Accueil");
        acc.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        acc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                accMouseClicked(evt);
            }
        });

        saisie.setBackground(new java.awt.Color(93, 58, 196));
        saisie.setForeground(new java.awt.Color(255, 255, 255));
        saisie.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/5.png"))); // NOI18N
        saisie.setText("Saisie");
        saisie.setActionCommand("");
        saisie.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        consulter.setBackground(new java.awt.Color(93, 58, 196));
        consulter.setForeground(new java.awt.Color(255, 255, 255));
        consulter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/12.png"))); // NOI18N
        consulter.setText("Consulter");
        consulter.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        modifier.setBackground(new java.awt.Color(93, 58, 196));
        modifier.setForeground(new java.awt.Color(255, 255, 255));
        modifier.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Icon/edit.png"))); // NOI18N
        modifier.setText("Modifier");
        modifier.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(acc, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(saisie, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(modifier, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(consulter, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(Recherche, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(Recherche, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(acc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(saisie, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(modifier, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(consulter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void accMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_accMouseClicked
        //main.showForm(new Affichage());
    }//GEN-LAST:event_accMouseClicked

    private void searchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchFocusGained
        // TODO add your handling code here:

    }//GEN-LAST:event_searchFocusGained

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private Boutton.Button Recherche;
    private Boutton.Button acc;
    private Boutton.Button consulter;
    private Boutton.Button modifier;
    private java.awt.PopupMenu popupMenu1;
    private java.awt.PopupMenu popupMenu2;
    private Boutton.Button saisie;
    private javax.swing.JTextField search;
    // End of variables declaration//GEN-END:variables
}
