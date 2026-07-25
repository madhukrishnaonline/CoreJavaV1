package test;

public abstract class AClass 
{
	static
	{
		System.out.println("===Static Blocks===");
	}
	public AClass()
	{
		System.out.println("====AClass Constructor====");
	}
   public abstract void mk(int x);
   
   public void mk(int x,int y)
   {
	   System.out.println("====AClass mk(x,y)====");
	   System.out.println("The Value y :: "+y);
   }
}