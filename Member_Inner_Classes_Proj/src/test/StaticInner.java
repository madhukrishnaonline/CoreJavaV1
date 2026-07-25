package test;

public class StaticInner
{
   public static int a=10;
   public int b=20;
	
   public void mk()
   {
	   System.out.println("===OuterClass mk()===");
	   System.out.println("The Value a :: "+a);
	   System.out.println("The Value b :: "+b);
   }//OuterMethod
   public static class StaticInner2
   {
	  public static void mk()
	  {
		  System.out.println("===InnerClass static mk()===");
		  System.out.println("The Value a :: "+a);
	  }//InnerClass Static method
	  public void mk(int x)
	  {
		  System.out.println("===InnerClass  mk(x)===");
		  System.out.println("The Value a :: "+a);
		  System.out.println("The Value x :: "+x);
	  }//InnerClass Instance method
   }//InnerClass
}//OuterClass
