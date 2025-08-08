/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS;

/**
 *
 * @author Administrator
 */

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
    public static Connection connect() {
        try {
            // Load JDBC driver (from the JAR you added)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital?useSSL=false&serverTimezone=UTC",
                "root",    // your username (default is root)
                ""         // your password (blank if no password set)
            );

            return con;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

