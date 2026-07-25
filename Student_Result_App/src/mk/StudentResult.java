package mk;
import test.*;
import java.util.*;
public class StudentResult {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		System.out.println("Enter RollNo: ");
		int rollNo = sc.nextInt();
		int len = rollNo.length();
		if(rollNo==11) {
			System.out.println("Enter the Student Name:");
			String name = sc.nextLine();
			System.out.println("Enter the Branch :");
		     String br = sc.nextLine();
		    CheckBranch cb = new CheckBranch();
		     boolean bl = cb.verify(br);
		     if(bl) {
		    	 System.out.println("Enter the Marks of Sub-1:");
		    	 int s1 = sc.nextInt();
		     }
		     else {
		    	 System.out.println("Invalid Branch...");
		     }
		}
		else {
			System.out.println("Invalid RollNo....");
		}
     sc.close();
	}
}
