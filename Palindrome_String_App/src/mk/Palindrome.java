package mk;
import java.util.*;
public class Palindrome {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while(true) {
		System.out.println("Enter the String :");
		String str = sc.nextLine();
		int len= str.length();
		int count =0;
		int k=len-1;
		for(int i=0;i<=len-1;i++) {
			char ch1 = str.charAt(i);//starting from index 0
			char ch2 = str.charAt(k);//ending from index len-1 
	  if(ch1==ch2) {
		  count++;
	  }
	  k--;
		}//end of loop
		if(count==len) {
			System.out.println("Palindrome String...");
			break;
		}
		else {
			System.out.println("Non-Palindrome String...");
		}
		}
		sc.close();
	}
}