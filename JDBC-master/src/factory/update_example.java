package factory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class update_example {

	public static void main(String[] args) throws Exception {
		Connection con = DBConn.getConn();
		Statement stmt = con.createStatement();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter emp id to udate:");
		String empid = sc.nextLine();
		
		System.out.print("Enter new Salary:");
		double newSalary = sc.nextDouble();

		int rowAffected = stmt.executeUpdate("UPDATE emp1 SET salary = "+newSalary+ "WHERE empid ='"+empid+"'");

		
		if(rowAffected > 0) System.out.println("Record Updated Succesfully");
		else System.out.println("Employee update not found.Update Failed");
		
		stmt.close();
		sc.close();
		con.close();
		
	}

}
