package test;

public class Deposit implements Transaction
{
   public void process(int amt)
   {
	   System.out.println("Amount Deposited....");
	   b.bal = b.bal+amt;
	   System.out.println("Balance Amount :: "+b.getBalance());
	   System.out.println("Transaction Completed Successfully...");
   }
}
