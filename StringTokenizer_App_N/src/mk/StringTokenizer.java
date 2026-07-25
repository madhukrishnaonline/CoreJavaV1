package mk;
import java.util.*;
public class StringTokenizer {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		  System.out.println("Enter the String:");
		  String str = sc.nextLine();
		  System.out.println("Enter the Delimeter:");
		  String dm = sc.nextLine();
		  StringTokenizer st = new StringTokenizer(str, dm);
		  System.out.println("Count Tokens:"+st.countTokens());
		  sc.close();	
	}
}
