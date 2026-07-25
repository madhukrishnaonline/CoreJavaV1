package mk;
import java.util.*;
import test.*;
public class MainBank {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		while(true) {
	    	System.out.println("Enter the PinNo : ");
	    	int pinNo = sc.nextInt();
	    	CheckPinNo cpn = new CheckPinNo();
	    	boolean bl = cpn.verify(pinNo);
	    	if(bl) {
	    		System.out.println("***Select the option***");
				System.out.println("1.Withdraw\n2.Deposit");
				System.out.println("Enter the Option : ");
				int opt = sc.nextInt();
				switch(opt) {
				case 1:
				    System.out.println("Enter the Amount :");
				    int amt = sc.nextInt();
				    if(amt>0 && amt%100==0) 
				    {
				    WithDraw wd = new WithDraw();
	                    wd.Process(amt);
				    }else {
				    	System.out.println("Invalid amt...");
				    }
				    break;
				case 2:
					System.out.println("Enter the Amount :");
				    int amnt = sc.nextInt();
				    if(amnt>0 && amnt%100==0) {
				   Deposit dt = new Deposit();
				    dt.Process(amnt);
				    } else {
				    	System.out.println("Invalid amnt...");
				    }
				   break;
				    default:
				    	System.out.println("Invalid Option....");
			 }
	    	}
	    	else {
	    		System.out.println("Invalid PinNo...");
	    	}
	    }
	}
}
