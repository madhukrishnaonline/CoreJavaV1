package main;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Tokenizer {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String :: ");
        String str = sc.nextLine();
        System.out.println("Enter the delimeter to delete ::");
        String dm = sc.nextLine();
        StringTokenizer st = new StringTokenizer(str,dm);
        System.out.println("Count :: "+st.countTokens());
        while(st.hasMoreTokens())
        {
        	System.out.println("Token :: "+st.nextToken());
        	System.out.println("Count :: "+st.countTokens());
        }
        sc.close();
	}
}
