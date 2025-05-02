/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Bezara
 */
public class ConnectDb {

    private static java.sql.Connection con;
    private static java.sql.Statement stat;
    private static java.sql.PreparedStatement prepare;

    public void setCon(java.sql.Connection aCon) {
        con = aCon;
    }

    public void setStat(java.sql.Statement aStat) {
        stat = aStat;
    }

    public void setPrepare(java.sql.PreparedStatement aPrepare) {
        prepare = aPrepare;
    }

    public java.sql.Connection getCon() {
        return con;
    }

    public java.sql.Statement getStat() {
        return stat;
    }

    public java.sql.PreparedStatement getPrepare() {
        return prepare;
    }

    public ConnectDb() {
    }

    public ConnectDb(Connection con) {
        this.con = con;
    }

    public static java.sql.Connection OpenCon() throws SQLException {
        return ConnectDb.con = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/fokontany?allowMultiQueries=true", "pma", "");
    }

    public static Connection OpenCon(String driverLink) throws SQLException {
        return ConnectDb.con = java.sql.DriverManager.getConnection(driverLink);
    }

    public static void CloseCon() throws SQLException {
        ConnectDb.con.close();
    }

    public static Statement CreatStatements() throws SQLException {
        return ConnectDb.stat = ConnectDb.con.createStatement();
    }

    public static void ExecutesQueries(String queries) {
        try {
            ConnectDb.stat.executeQuery(queries);
        } catch (SQLException ex) {
            Logger.getLogger(ConnectDb.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public static java.sql.PreparedStatement Prepare(String commande) throws SQLException {
        return ConnectDb.prepare = ConnectDb.con.prepareStatement(commande);
    }

    public static void Confirm() throws SQLException {
        ConnectDb.prepare.executeUpdate();
    }

}
