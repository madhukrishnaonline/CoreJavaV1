package test;

public class UserOne implements Runnable
{
	public Printer p = null;
	
	public UserOne(Printer p)
	{
		this.p=p;
	}
	@Override
	public void run() 
	{
		try {
			p.Print(5, "Madhu");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
