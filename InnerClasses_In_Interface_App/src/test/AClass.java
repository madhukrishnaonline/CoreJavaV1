package test;
public abstract class AClass {
	public static int x=40;
	public int y=50;
   public class ASubClass {
	   public void mk1() {
		   System.out.println
		   ("===InnerClass AbstractClass Instance Method mk1()===");
		   System.out.println("The Value x:"+x);
		   System.out.println("The Value y:"+y);
	   }//InnerClass Instance Method
   }//Instance InnerClass 
	   public static class ASubClass2 {
	   public static void mk2() {
		   System.out.println
		   ("===InnerClass AbstractClass Static Method mk2()===");
		   System.out.println("The Value x:"+x);
	   }//InnerClass Static Method
   }//Static InnerClass
}//outerclass AbstractClass
