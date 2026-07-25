package test;

public class Blockk {
  
	public static void mk()
	{
		System.out.println("===static mk()===");
	}
	public void m1()
	{
		System.out.println("===m1()===");
	}
	static 
	{
		System.out.println("===Static Block(PClass)===");
	}
	{
		System.out.println("===Instance Block(PClass)===");
	}
}
