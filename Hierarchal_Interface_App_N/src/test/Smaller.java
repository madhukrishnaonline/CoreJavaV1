package test;

public class Smaller implements IComparable
{
   public int compare(int x,int y)
   {
	   if(x<y)
	   {
		   System.out.println("Smaller Number :: "+y);
		   return y;
	   }
	   else
	   {
		   System.out.println("Smaller Number :: "+x);
		   return x;
	   }
   }
}
