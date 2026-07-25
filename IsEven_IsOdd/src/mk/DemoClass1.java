package mk;
import java.util.Scanner;
import test.EvenOdd;
public class DemoClass1 {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = s.nextInt();
		EvenOdd ie = new EvenOdd();
		int result = ie.isEven(n);
		System.out.println("Given number is:"+result);
		s.close();
	}

}
