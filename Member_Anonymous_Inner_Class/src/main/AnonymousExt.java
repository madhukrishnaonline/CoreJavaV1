package main;

import test.ITest;
import test.PClass;

@SuppressWarnings("unused")
public class AnonymousExt
{
	public static void main(String[] args)
	{
		System.out.println("****Extension Classes****");
        PClass pc = new PClass()
        {
        	@Override
            public void mk(int x,int y)
            {
            	System.out.println("===ExtensionClass mk(x,y)===");
            	System.out.println("The Value y :: "+y);
            }
        	public void m1()
        	{
        		System.out.println("===Extension Class m1()===");
        	}
  		};
  		pc.mk(111, 222);
  		
  		System.out.println("****Implementation Classes****");
  		ITest it = new ITest()
  		{
  			@Override
  			public void mk(String str)
  			{
  				System.out.println("===Implementation Class mk(str)===");
  				System.out.println("Str :: "+str);
  			}
  		};
  		it.mk("Madhu");
  		it.kmk(999);
	}
}