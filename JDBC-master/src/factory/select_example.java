package factory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class select_example {
    public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn();
        Statement stmt = con.createStatement();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter emp id to search: ");
        String empid = sc.nextLine();

        ResultSet rs = stmt.executeQuery(
            "SELECT * FROM emp1 WHERE empid = '" + empid + "'");

        if (rs.next()) {
            System.out.println("empid: " + rs.getString("empid"));
            System.out.println("Name: " + rs.getString("empname"));
            System.out.println("Department: " + rs.getString("department"));
            System.out.println("Salary: " + rs.getDouble("salary"));
        } else {
            System.out.println("Employee not found!");
        }

        rs.close();
        stmt.close();
        sc.close();
        con.close();
    }
}
