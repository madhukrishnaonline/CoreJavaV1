package test;

public class Deposit implements Transaction
{
   public void process(int amt)
   {
	   System.out.println("Amount "+amt+" Deposited...");
	   b.bal = b.bal+amt;
	   System.out.println("Current Balance :: "+b.getBalance());
	   System.out.println("Transaction completed Successfully....");
   }
}
