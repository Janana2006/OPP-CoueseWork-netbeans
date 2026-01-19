package code;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Database {

    private static final String URL  = "jdbc:mysql://localhost:3306/abc_computer";
    private static final String USER = "root";
    private static final String PASS = "";   // password තියෙනව නම් එය

    private static Connection con;   // 🔹 single shared connection

    public static Connection connect() {
        if (con != null) {
            return con;              // පළවෙනි සම්බන්ධය reuse කරන්න
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("DB Connected");
            return con;
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "MySQL JDBC Driver not found\n" + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Database connection error\n" + e.getMessage());
        }
        return null;
    }

    public static void close() {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException ignored) {}
            con = null;
        }
    }
}
