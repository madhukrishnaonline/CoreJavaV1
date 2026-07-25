package mk;
import java.util.*;
public class Palindrome {
	@SuppressWarnings("removal")
	public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  while(true)
	  {
	  System.out.println("Enter the String:");
	  String str = new String(sc.nextLine());
	  int count = 0;
	  int k=str.length()-1;
	  for(int i=0;i<=str.length()-1;i++)
	  {
		  char ch1 = str.charAt(i);
		  char ch2 = str.charAt(k);
	  if(ch1==ch2)
	  {
		  count++;
	  }
	  k--;
	  }//end of loop
	 if(count==str.length())
	  {
		  System.out.println("Palindrome String...");
	  }
	  else
	  {
		  System.out.println("Not a Palindrome String...");
	   }
	  }//end of loop
	  /*System.out.println("Enter the Number:");
	  Integer n = new Integer(sc.nextInt());
	  for(int v=0;v<=n.)*/
	  //ssc.close();
	}
}
