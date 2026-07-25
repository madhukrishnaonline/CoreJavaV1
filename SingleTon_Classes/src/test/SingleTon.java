package test;

public class SingleTon 
{
  private int a;
  
  private SingleTon()
  {
	  System.out.println("===Constructor===");
  }
  
  private static SingleTon st = null;
  
//  static
//  {
//		  st = new SingleTon();
//  }
  
  public static SingleTon pattern()
  {
	  //st.mk();
	  if(st==null)
	  {
	      st = new SingleTon();
	  }
	  return st;
  }
  public void mk()
  {
	  System.out.println("===SingleTon===");
	  System.out.println("The Value a ::"+a);
	  this.m1();
  }
  private void m1()
  {
	  System.out.println("==Private m1()==");
  }
}