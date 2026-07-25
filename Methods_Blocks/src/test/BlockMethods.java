package test;

public class BlockMethods 
{
	public static void m1()
    {
    	System.out.println("Static Method");
    }
    static 
    {
    	System.out.println("Static Block");
    }
    public void m2()
    {
    	System.out.println("instance Method");
    }
    //instance Block
    {
    	System.out.println("instance Block");
    }
}
