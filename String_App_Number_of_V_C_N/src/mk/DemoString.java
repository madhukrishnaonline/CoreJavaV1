package mk;
import java.util.*;
public class DemoString {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the String :");
	String str = sc.nextLine();
	int len = str.length();
	int alphabets=0,numbers=0,count=0;
    int k = len-1; 
	for(int i=0;i<=len-1;i++) {
		char ch = str.charAt(i);
		switch(ch) {
		case 'a':count++;
		case 'A':count++;
		break;
		case 'e':count++;
		case 'E':count++;
		break;
		case 'i':count++;
		case 'I':count++;
		break;
		case 'o':count++;
		case 'O':count++;
		break;
		case 'u':count++;
		case 'U':count++;
		break;
		}//end of switch
		int p=(int)ch;
		if(p>=65 && p<=90) {
			alphabets++;
		}
		if(p>=97 && p<=122) {
			alphabets++;
		}
		if(p>=48 && p<=57) {
			numbers++;
		}
	}//end of loop
	System.out.println("Count of Vowels :"+count);
	System.out.println("Count of Consonants :"+(alphabets-count));
	System.out.println("Count of Numbers :"+numbers);
	System.out.println("Count of Others :"+(len-(alphabets+numbers)));
	sc.close();
	}
}
