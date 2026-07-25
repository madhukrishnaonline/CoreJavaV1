package main;

import java.util.Scanner;
import java.util.StringJoiner;
import java.util.StringTokenizer;

public class StringJoiner1 
{
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
          StringJoiner sj = new StringJoiner("/");
          System.out.println(sj.setEmptyValue("No Data Available in StringJoiner..."));
          //System.out.println(sj.toString());
          System.out.println("Enter the Data to be added :: ");
          sj.add(sc.nextLine());
          sj.add(sc.nextLine());
          sj.add(sc.nextLine());
          System.out.println(sj.toString());
          StringJoiner sj2 = new StringJoiner("-");
          System.out.println("Enter the Data to be Added :: ");
          sj2.add(sc.nextLine());
          sj2.add(sc.nextLine());
          sj2.add(sc.nextLine());
          System.out.println(sj2.toString());
          sj.merge(sj2);
          System.out.println(sj.toString());
          System.out.println("length :: "+sj.length());
          System.out.println("Enter the Delimeter ");
          String dm = sc.nextLine();
//          StringTokenizer st = new StringTokenizer(sj,dm);
//          while(st.hasMoreTokens())
//          {
//        	  System.out.println(st.nextToken());
//          }
//         System.out.println(st);
          sc.close();
	}
}
