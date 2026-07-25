package test;

public abstract class AClass 
{
    public class Inner2{
    	public void mk()
    	{
    		System.out.println("===Instance InnerClass in AClass Inner2 mk()===");
    	}//innerClass  Instance Method
    }//innerClass
    public static class inner3
    {
    	public static void mk1()
    	{
    		System.out.println("===Static InnerClass in AClass Inner3 mk1()===");
    	}//innerClass Static Method
    }//innerClass Static
    public void m()
    {
    	 class Local
    	{
    		public void kk()
    		{
    			System.out.println("====LocalInnerClass in AbstractClass Local====");
    			System.out.println("    Instance kk()");
    		}//InstanceMethod of LocalInnerClass
    	}//localInnerClass
    	 Local lc = new Local();
    	 lc.kk();
    }//OuterClass Method
}//outerAbstractClass
