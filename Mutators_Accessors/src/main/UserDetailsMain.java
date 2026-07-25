package main;

import java.util.Scanner;

import sub.UserDetails;

public class UserDetailsMain {

	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	    System.out.println("Enter User Id :: ");
	    String uId = sc.nextLine();
	    System.out.println("Enter User Password :: ");
	    String uPswrd = sc.nextLine();
	    System.out.println("Enter User Address :: ");
	    String uAddr = sc.nextLine();
	    System.out.println("Enter User City :: ");
	    String uCity = sc.nextLine();
	    System.out.println("Enter User Name :: ");
	    String uName = sc.nextLine();
	    System.out.println("Enter User Cell :: ");
	    long uCell = sc.nextLong();
	    UserDetails ud = new UserDetails();
	    ud.setuAddr(uAddr);
	    ud.setuCell(uCell);
	    ud.setuCity(uCity);
	    ud.setuId(uId);
	    ud.setuName(uName);
	    ud.setuPswrd(uPswrd);
	    ud.getUserDetails();
	   sc.close();
	}
}
