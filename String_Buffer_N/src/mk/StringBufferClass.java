package mk;
import java.util.*;
public class StringBufferClass {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuffer sb = new StringBuffer();
		System.out.println("Default Capacity :"+sb.capacity());
		System.out.println("Length :"+sb.length());
		System.out.println("Enter the data to be added to the StringBuffer:");
		String str = sc.nextLine();
		sb.append(str);
		System.out.println("Capacity :"+sb.capacity());
		System.out.println("Length :"+sb.length());
		System.out.println("Data :"+sb.toString());
		System.out.println("Enter the data to be added to the StringBuffer:");
		String str1 = sc.nextLine();
		sb.append(str1);
		System.out.println("Capacity :"+sb.capacity());
		System.out.println("Length :"+sb.length());
		System.out.println("Data :"+sb.toString());
		System.out.println("Enter the data to be added to the StringBuffer:");
		String str3 = sc.nextLine();
		sb.append(str3);
		System.out.println("Capacity :"+sb.capacity());
		System.out.println("Length :"+sb.length());
		System.out.println("Data :"+sb.toString());
		sb.append("S/o Nagaseshulu Kummari");
		System.out.println("Capacity :"+sb.capacity());
		System.out.println("Length :"+sb.length());
		System.out.println("Data :"+sb);
		sc.close();
	}
}
