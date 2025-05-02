package Tableau;

import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import javax.swing.JTable;


public class Table extends JTable {

    public Table() {
        initComponents();
        setDefaultRenderer(Object.class, new TableGradientCell());
        getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background");
        scroll.putClientProperty(FlatClientProperties.STYLE, ""
                + "border:3,0,3,0,$Table.background,10,10");
        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverTrackColor:null");
        getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:$TableHeader.background");

        setShowHorizontalLines(true);
        setGridColor(new Color(230, 200, 230));
        setRowHeight(40);
        //setVerticalScrollBar(new ScrollBarCustom());
        getTableHeader().setReorderingAllowed(false);

    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        scroll = new javax.swing.JScrollPane();

        setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{
                    "ID", "Nom", "Prenom", "Date de nassance", "sexe"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false
            };

            @Override
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        scroll.setViewportView(this);
        if (this.getColumnModel().getColumnCount() > 0) {
            this.getColumnModel().getColumn(0).setPreferredWidth(10);
            this.getColumnModel().getColumn(1).setPreferredWidth(150);
            this.getColumnModel().getColumn(2).setPreferredWidth(150);
        }

    }

    private javax.swing.JScrollPane scroll;
}
