/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.sql.*;

/**
 *
 * @author Bezara
 */
public class ConnectDb {

    private static java.sql.Connection con;

    public static Connection OpenCon() throws SQLException {
        return ConnectDb.con = DriverManager.getConnection("JDBC:mysql://localhost:3306/fokontany?AllowMultyQueries=TRUE", "pma", "");
    }

    public static void closeCon() throws SQLException {
        ConnectDb.con.close();
    }
}
