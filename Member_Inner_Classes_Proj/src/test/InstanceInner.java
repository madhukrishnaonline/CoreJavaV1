package test;

public class InstanceInner 
{
	 public static int a=123;
	 public int b=132;
	   
	 public void kmk()
	   {
		   System.out.println("===OuterClass kmk()===");
		   System.out.println("The Value a :: "+a);
		   System.out.println("The Value b :: "+b);
	   }//OuterMethod
	   public class InstanceInner2
	   {
		  public static void kmk()
		  {
			  System.out.println("===InnerClass static kmk()===");
			  System.out.println("The Value a :: "+a);
		  }//InnerClass Static method
		  public void kmk(int x)
		  {
			  System.out.println("===InnerClass  kmk(x)===");
			  System.out.println("The Value a :: "+a);
			  System.out.println("The Value x :: "+x);
			  System.out.println("The Value b :: "+b);
		  }//InnerClass Instance method
	   }//InnerClass
}//outerClass
