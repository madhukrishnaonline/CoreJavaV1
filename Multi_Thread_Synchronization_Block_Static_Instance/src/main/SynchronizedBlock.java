package main;

import test.Printer;
import test.UserOne;
import test.UserTwo;

public class SynchronizedBlock {

	public static void main(String[] args) 
	{
        Printer p = new Printer();
        
        UserOne uo = new UserOne(p);
        UserTwo ut = new UserTwo(p);
        
        Thread t1 = new Thread(uo);
        Thread t2 = new Thread(ut);
        
        t1.start();
        t2.start();
	}

}
