package mk;
import java.util.*;
import test.*;
public class StudentMain
{
	public static void main(String[] AA)
	{
		Scanner a = new Scanner(System.in);
		System.out.println("Enter the Student Marks of Sub-1 : ");
		int s1 = a.nextInt();
		System.out.println("Enter the Student Marks of Sub-2 : ");
		int s2 = a.nextInt();
		System.out.println("Enter the Student Marks of Sub-3 : ");
		int s3 = a.nextInt();
		System.out.println("Enter the Student Marks of Sub-4 : ");
		int s4 = a.nextInt();
		System.out.println("Enter the Student Marks of Sub-5 : ");
		int s5 = a.nextInt();
		System.out.println("Enter the Student Marks of Sub-6 : ");
		int s6 = a.nextInt();
		 System.out.println("==Student Marks==");
		TotalMarks tm = new TotalMarks();
		int totMarks = tm.calculate(s1, s2, s3, s4, s5, s6);
		System.out.println("TotalMarks : "+totMarks);
	  Percentage p = new Percentage();
	 float per =  p.generate(totMarks);
	 System.out.println("Percentage : "+per);
		a.close();
	}
}
