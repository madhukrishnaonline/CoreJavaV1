package test;

public class FClass 
{
  public final int a;
  public static final int b;
  public final float f;
  
  static
  {
	   System.out.println(b=100);
  }
  
  {
	  System.out.println(a=300);
  }
  
  public final void mk(int x)
  {
	  System.out.println("===final mk(x)===");
	  System.out.println("The Value x :: "+x);
  }
  public FClass(float f)
  {
	this.f = f;
  }
  
  public final class IFClass
  {
	  public final void mm()
	  {
		  System.out.println("===Inner Final Class final mm()===");
	  }
  }//InnerClass Final
}//OutrClass
