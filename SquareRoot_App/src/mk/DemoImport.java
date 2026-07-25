package mk;
import java.util.*;
public class DemoImport {
	public static void main(String[] AA) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Value :");
		double val = sc.nextDouble();
		double r= Math.sqrt(val);
		System.out.println("sqrt of "+val+"is "+r);
		System.out.println("Enter the Value :");
		double val1 = sc.nextDouble();
		double r1= Math.cbrt(val1);
		System.out.println("cbrt of  "+val1+"is "+r1);
		System.out.println("Enter the Value :");
		double val2 = sc.nextDouble();
		 double r2 = Math.ceil(val2);
		 System.out.println("Ceil of  "+val2+"is "+r2);
		 System.out.println("Enter the Value :");
		double val3 = sc.nextDouble();
		 double r3 = Math.floor(val3);
		 System.out.println("floor of  "+val3+"is "+r3);
		 System.out.println("Enter the Value :");
		 double val4 = sc.nextDouble();
		 System.out.println("Enter the Value :");
		 double val5 = sc.nextDouble();
		 double r4 = Math.max(val4, val5);
		 System.out.println("The Maximum Value is :"+r4);
		sc.close();
	}
}
