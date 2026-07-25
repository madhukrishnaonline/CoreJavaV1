package main;

import java.util.InputMismatchException;
import java.util.Scanner;

@SuppressWarnings("serial")
public class StudentMain extends Exception
{
	public StudentMain(String msg)
	{
		super(msg);
	}
	@SuppressWarnings({ "deprecation", "rawtypes", "resource" })
	public static void main(String[] args) 
			throws ClassNotFoundException, InstantiationException, IllegalAccessException
	{
        Scanner sc = new Scanner(System.in);
        try
        {
        	System.out.println("Enter Student HallTicket :: ");
            String hTicket = sc.nextLine();
            int len = hTicket.length();
            if(len!=11)
            {
            	StudentMain sm = new StudentMain("Invalid HallTicket....");
            	throw sm;
            }//end of if
            String code = hTicket.substring(6,8);
            Class c1 = Class.forName("test.GenerateBranch");
            test.GenerateBranch gb = (test.GenerateBranch)c1.newInstance();
            String brnch = gb.generate(code);
            if(brnch==null)
            {
            	StudentMain sm = new StudentMain("Invalid Branch Code...");
            	throw sm;
            }//end of if
            System.out.println("Enter Student Name :: ");
            String sName = sc.nextLine();
            System.out.println("Enter the Branch :: ");
            String br = sc.nextLine().toUpperCase();
            Class c = Class.forName("test.CheckBranch");
            test.CheckBranch cb = (test.CheckBranch)c.newInstance();
            boolean bl = cb.verify(br);
            if(!bl)
            {
            	StudentMain sm = new StudentMain("Invalid Branch...");
            	throw sm;
            }//end of if
           System.out.println("Enter SIX Sub-Marks :: ");
           float per =0;
           int totMarks=0;
           int marks = 1;
           boolean p=false;
           while(marks<=6)
           {
        	   System.out.println("Enter Sub-"+marks+" Marks");
        	   int mark = sc.nextInt();
        	   if(mark<0 || mark>100)
        	   {
        		   StudentMain sm = new StudentMain("Invalid Marks...");
        		   throw sm;
        	   }//end of if
        	   if(mark>=0 && mark<=34)
        	   {
        		   p=true;
        	   }//end of if
        	   totMarks = totMarks+mark;
        	   marks++;
           }//end of loop
            per = totMarks/6;
            System.out.println("Student HallTicket :: "+hTicket);
            System.out.println("Student Name :: "+sName);
            System.out.println("Student Branch :: "+br);
            System.out.println("Total Marks :: "+totMarks);
            System.out.println("Percentage :: "+per);
            Class c2 = Class.forName("test.StudentResult");
            test.StudentResult sr = (test.StudentResult)c2.newInstance();
            String result = sr.getResult(p, per);
            System.out.println("Result :: "+result);
        }//end of try
        catch(InputMismatchException ime)
        {
        	System.out.println("Enter Integer Values Only....");
        }
        catch(StudentMain sm)
        {
        	System.out.println(sm.getMessage());
        }
  sc.close();
	}
}