package test;

public class UserTwo  implements Runnable
{
	public Printer p = null;
	
	public UserTwo(Printer p)
	{
		this.p=p;
	}
	@Override
	public void run() 
	{
		try {
			p.Print(5, "Krishna");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
