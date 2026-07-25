package test;

public class Display 
{
  public Display(int x)
  {
	  System.out.println("====Constructor====");
	  System.out.println("The Value x :: "+x);
  }
  public void m1(int x)
  {
	  System.out.println("===Instance m1(x)===");
	  System.out.println("The Value x :: "+x);
  }
  public static void m2(int x)
  {
	  System.out.println("===Static m1(x)===");
	  System.out.println("The Value x :: "+x);
  }
}
