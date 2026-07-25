package test;

public class LocalInner 
{
	 public static int a=90;
	   public int b=80;
	   
	   public void aaa()
	   {
		   System.out.println("===OuterClass aa()===");
		   System.out.println("The Value a :: "+a);
		   System.out.println("The Value b :: "+b);
		   class LocalInner2
		   {
			   static void aa()
			  {
				  System.out.println("===LocalClass static aa()===");
				  System.out.println("The Value a :: "+a);
			  }//InnerClass Static method
			   void aa(int x)
			  {
				  System.out.println("===LocalClass  aa(x)===");
				  System.out.println("The Value a :: "+a);
				  System.out.println("The Value x :: "+x);
			  }//InnerClass Instance method
	   }//LocalInnerClass
		   LocalInner2 li = new LocalInner2();
		   LocalInner2.aa();
		   li.aa(000);
	   }//OuterClassMethod  
}//outerClass
