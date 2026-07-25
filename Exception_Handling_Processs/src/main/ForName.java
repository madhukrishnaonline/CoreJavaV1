package main;

@SuppressWarnings("rawtypes")
public class ForName 
{
	@SuppressWarnings("deprecation")
	public static void main(String[] args) 
			throws ClassNotFoundException,IllegalAccessException,
			                                           InstantiationException
	{
        Class c = Class.forName("test.Display");
        test.Display ob = (test.Display) c.newInstance();
        ob.mk(111);
	}
}
