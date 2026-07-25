package test;

public interface ITest1 
{
   void mk(int x);
   default void mk(int x,int y)
   {
	   System.out.println("====ITest1 Default mk(x,y)====");
	   System.out.println("The Value x :: "+x+"\nThe Value y :: "+y);
   }
}
