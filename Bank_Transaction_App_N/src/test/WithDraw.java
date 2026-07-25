package test;

public class WithDraw implements Transaction
{
	@Override
   public void process(int amt)
   {
	   if(amt<b.bal)
	   {
		     System.out.println("Amount WithDrawn :: "+amt);
		     b.bal = b.bal-amt;
		     System.out.println("Remaining Balance :: "+b.getBalance());
		     System.out.println("Transaction Completed Successfully....");
	   }
	   else
	   {
		   System.out.println("Insufficient funds....");
	   }
   }
}
