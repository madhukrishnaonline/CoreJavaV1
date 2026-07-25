package test;

public class PClass2 
{
   public void mk(int x)
   {
	   System.out.println("===PClass2 mk(x)===");
	   System.out.println("The Value x :: "+x);
   }
   public void mk(int x,int y)
   {
	   this.mk(x);
	   System.out.println("===PClass2 mk(x,y)===");
	   System.out.println("The Value y :: "+y);
   }
}
