package test;

public interface ITest
{
  void mk(String str);
  
  default void kmk(int y)
  {
	 System.out.println("===ITest kmk(y)===");
	 System.out.println("The Value y :: "+y);
  }
}
