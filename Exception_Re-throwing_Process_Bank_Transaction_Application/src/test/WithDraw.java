package test;

@SuppressWarnings("serial")
public class WithDraw extends Exception implements Transaction
{
	public WithDraw() {
		//0-Parameter Constructor
	}
	public WithDraw(String msg)
	{
		super(msg);
	}
   public void process(int amt) throws WithDraw
   {
	  try
	  {
		  if(!(amt<b.bal))
		   {
			   WithDraw wd = new WithDraw("Insufficient Funds...");
			   throw wd;
		   }//end of if
		  System.out.println("Amount WithDrawn :: "+amt);
		  b.bal = b.bal-amt;
		  System.out.println("Balance Amount :: "+b.getBalance());
		  System.out.println("Transaction Completed Successfully...");
	  }//end of try
	  catch(WithDraw wd)
	  {
		  throw wd;
	  }//end of catch
   }
}
