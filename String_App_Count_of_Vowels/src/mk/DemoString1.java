package mk;
import java.util.*;
public class DemoString1 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the String :");
	String str = sc.nextLine().toLowerCase();
	int len = str.length();
	int count=0;
	for(int i=0;i<=len-1;i++)
	{
		char ch = str.charAt(i);
		switch(ch) {
		case 'a': count++;
		break;
		case 'e':count++;
		break;
		case 'i':count++;
		break;
		case 'o':count++;
		break;
		case 'u':count++;
		break;
		}
	}
	System.out.println("Number of Vowels :"+count);
		sc.close();
	}
}
