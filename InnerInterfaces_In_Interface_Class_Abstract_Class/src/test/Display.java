package test;

public class Display
{
  public static interface IInner1
  {
	  void abs1();
  }//InnerInterface static
  public interface IInner2
  {
	  void abs2();
  }//InnerInterface instance
  public void dis()
  {
	   interface ILocal
	  {
		  void abs3();
	  }//LocalInterface 
	   ILocal il =()->
	   {
		   System.out.println("****LocalInterface in Class****");
		   System.out.println("   abs3()  ");
	   };
	   il.abs3();
  }//OuterClass Method
}//OuterClass
