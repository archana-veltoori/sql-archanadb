package factory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
public class JDBC_Insertion {
    public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn();
        Statement stmt = con.createStatement();
        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.println("Enter empid:");
        String empid = sc.nextLine();

        System.out.println("Enter empname:");
        String empname = sc.nextLine();

        System.out.println("Enter department:");
        String department = sc.nextLine();

        System.out.println("Enter salary:");
        double salary = sc.nextDouble();

        
        int i = stmt.executeUpdate("INSERT INTO emp1 (empid, empname, department, salary) VALUES ('"
                + empid + "', '" + empname + "', '" + department + "', " + salary + ")");

        // Output message
        if (i == 1)
            System.out.println("Record inserted successfully.");
        else
            System.out.println("Insertion failed.");

        // Closing resources
        stmt.close();
        con.close();
        sc.close();
    }
}