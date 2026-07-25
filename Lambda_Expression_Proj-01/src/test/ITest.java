package test;

public interface ITest
{
   void mk(int x)
   ;
 //  void kmk(int y);
   default void kmk(int y)
   {
	   System.out.println("The Value y :: "+y);
   }
}
