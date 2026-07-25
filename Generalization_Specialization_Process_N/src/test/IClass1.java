package test;

public class IClass1 implements ITest1
{

	@Override
	public void mk(int x) 
	{
		System.out.println("===IClass1 mk(x)===");
	   System.out.println("The Value x :: "+x);	
	}
	public void m1(int z)
	{
		System.out.println("===IClass1 m1(z)===");
		System.out.println("The Value z :: "+z);
	}
}
