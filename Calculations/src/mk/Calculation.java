package mk;

import test.*;
import java.util.Scanner;

public class Calculation {

	public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the x value:");
         int val1 = sc.nextInt();
         System.out.println("Enter the y value:");
         int val2 = sc.nextInt();
         System.out.println("====choice====");
         System.out.println("1.add\n2.sub\n3.mul\n4.div\n5.avg\n6.modDiv");
         System.out.println("Enter th choice:");
         switch(sc.nextInt())
         {
         case 1:
        	   Add a = new Add();
        	   int res1 = a.add(val1, val2);
        	   System.out.println(res1);
        	 break;
         case 2:
        	 Subtraction s = new Subtraction();
        	 System.out.println(s.sub(val1,val2));
        	 break;
         case 3:
        	 System.out.println(new Multiply().multiply(val1, val2));
        	 break;
         case 4:
        	 System.out.println(new Division().div(val1,val2));
        	 break;
         case 5:
        	 System.out.println(new Avg().avg(val1, val2));
        	 break;
         case 6:
        	 System.out.println(new ModDivision().modDiv(val1, val2));
        	 break;
        	 default:
        		 System.out.println("Invalid choice...");
         }
         sc.close();
	}
}