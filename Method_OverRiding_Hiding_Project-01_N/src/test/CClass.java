package test;

public class CClass  extends PClass
{
	public CClass()
	{
	   System.out.println("===CClass()===");	
	}
	public static void m1()
	{
		System.out.println("===CClass m1()===");
	}
	@Override
  public void mk(int y)
  {
	  System.out.println("===CClass===");
	  System.out.println("The Value :: "+y);
  }
}
