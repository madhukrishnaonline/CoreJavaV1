package test;

public class Printer
{
   public synchronized void Print(int n,String name) throws InterruptedException
   {
	    for(int i=1;i<=5;i++)
	    {
	    	System.out.println("Print out for "+name);
	    	 Thread.sleep(2000);
	    }
   }
}
