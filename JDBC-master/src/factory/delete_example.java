package factory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class delete_example {

	public static void main(String[] args) throws Exception {
		Connection con = DBConn.getConn();
		Statement stmt = con.createStatement();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter emp id to udate:");
		String empid = sc.nextLine();

		int rowAffected = stmt.executeUpdate("DELETE FROM emp1 WHERE empid= '"+empid+"'");

		
		if(rowAffected > 0) System.out.println("Record deleted Succesfully");
		else System.out.println("Employee not found.Deletion Failed");
		
		stmt.close();
		sc.close();
		con.close();
		
	}

}
