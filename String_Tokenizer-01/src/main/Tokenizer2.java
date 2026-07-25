package main;

import java.util.Scanner;
import java.util.StringTokenizer;

public class Tokenizer2 {

	public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter the String ::");
         String str = sc.nextLine();
         System.out.println("Enter the Delimeter ::");
         String dm = sc.nextLine();
         StringTokenizer st = new StringTokenizer(str,dm);
         //System.out.println("Count :: "+st.countTokens());
         while(st.hasMoreTokens())
         {
        	 String tk = st.nextToken();
//        	 System.out.println(tk);
        	 StringBuffer sb = new StringBuffer(tk);
             //sb.append(tk);
            // System.out.println("===Reverse Operation===");
             System.out.print(sb.reverse()+" ");
         }
         sc.close();
	}
}
