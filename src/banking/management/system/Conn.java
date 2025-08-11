/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package banking.management.system;
import java.sql.*;

public class Conn {  // ✅ Renamed to Conn
    Connection c;
    Statement s;

    public Conn() {
        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankingsystem", "root", "khushi@18");
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace(); // Print detailed error
        }
    }
}