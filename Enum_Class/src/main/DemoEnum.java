package main;

import test.Months;

public class DemoEnum
{
  public static void main(String[] args) 
	{
         Months m[] = Months.values();
         
         for(Months mon:m)
         {
        	 System.out.println(mon.toString()+" has "+mon.days+" days.....");
         }
         System.out.println(m.length);
	}
}
