package test;

public class CheckBalance implements Transaction
{
    public void process(int amt)
    {
	   System.out.println("Current Balance :: "+b.getBalance());
	   System.out.println("Transaction Completed Successfully....");
    }
}
