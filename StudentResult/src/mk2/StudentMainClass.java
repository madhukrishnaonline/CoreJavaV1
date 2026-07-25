package mk2;
import java.util.*;
import mk.*;
public class StudentMainClass {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the rollNo:");
		String rollNo = s.nextLine();
		int len = rollNo.length();
		if(len==10)
		{
			System.out.println("Enter the name:");
			String name = s.nextLine();
			System.out.println("Enter the branch:");
			String br = s.nextLine(); 
			CheckBranch cb = new CheckBranch();
			boolean k = cb.verify(br);
			if(k)
			{
				System.out.println("Enter the marks of sub-1:");
				int s1 = s.nextInt();
				System.out.println("Enter the marks of sub-2:");
				int s2 = s.nextInt();
				System.out.println("Enter the marks of sub-3:");
				int s3 = s.nextInt();
				System.out.println("Enter the marks of sub-4:");
				int s4 = s.nextInt();
				System.out.println("Enter the marks of sub-5:");
				int s5 = s.nextInt();
				System.out.println("Enter the marks of sub-6:");
				int s6 = s.nextInt();
				if((s1>=0 && s1<=100) && (s2>=0 && s2<=100) && (s3>=0 && s3<=100) && (s4>=0 && s4<=100) && (s5>=0 && s5<=100) && (s6>=0 && s6<=100))
				{
					TotalMarks tm = new TotalMarks();
					int totmarks = tm.Calculate(s1,s2,s3,s4,s5,s6);
					Percentage p = new Percentage();
					float per = p.generate(totmarks);
					System.out.println("==Details==");
					System.out.println("TotMarks:"+totmarks);
					System.out.println("percentage:"+per);
				}//end of if
				else
				{
					System.out.println("Invalid Marks...");
				}
			}//end of if
			else
			{
				System.out.println("Invalid Branch...");
			}
		}//end of if
		else 
		{
			System.out.println("Inavlid rollNo...");
		}
		s.close();
	}
}
