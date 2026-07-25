package test;

public class PClass2
{
   public String str;
   
   public void mk(int x)
   {
	   System.out.println("===PClass mk(x)===");
	   System.out.println("The Value x :: "+x);
   }
   public void mk(int x,int y)
   {
	   System.out.println("===PClass static mk(x,y)===");
	   System.out.println("The Value x :: "+y);
   }
}