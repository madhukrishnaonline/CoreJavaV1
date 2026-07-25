package test;

public class Classs 
{
  public abstract class IAClass1
  {
	  public abstract void abs1();
  }//InnerAbstractClass Instance
  
  public static abstract class IAClass2
  {
	  public abstract void abs2();
  }//InnerAbstractClass Static
  
  public static void mk()
  {
	   abstract class IAClass3
	   {
		   abstract void abs3();
	   }//LocalAbstract Class
	   IAClass3 iac = new IAClass3()
		{
		   public void abs3()
		   {
			   System.out.println("===LocalAbstractClass in Class===");
			   System.out.println("    abs3()");
		   }
		 };
		 iac.abs3();
  }//OuterClass Static Method
}//OuterClass
