package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestJDBC {
    public static void main(String[] args) {
        try {
            // 1. Fixed: "DriveManager" -> "DriverManager"
            Connection con = DriverManager.getConnection("jdbc:derby://localhost:1527/mydb", "admin", "admin");
            
            Statement stmt = con.createStatement();
            
            // 2. Fixed: "emplyee" -> "employee" (likely table name typo)
            // 3. Fixed: "value" -> "values" (SQL keyword)
            // 4. Fixed: missing closing parenthesis and quote in SQL
            // 5. Fixed: capture the return value of executeUpdate()
            int count = stmt.executeUpdate("insert into employee values('Alex', 44)");
            
            System.out.println("Count: " + count);
            
            // 6. Good practice: close resources
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}