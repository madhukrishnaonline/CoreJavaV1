package test;

public abstract class AClass 
{
    public static interface ITest3
    {
    	void abs6();
    }//InnerInterface Static
    public interface ITest4
    {
    	void abs7();
    }//InnerInterface Instance
    public void concrete()
    {
    	interface Local
    	{
    		void abs8();
    	}//LocalInterface
    	Local lc = ()->
    	{
    	 System.out.println("*****LocalInterface in AbstractClass*****");
    	 System.out.println("    abs8()");
    	};
    	lc.abs8();
    }//Outer AbstractClass Method
}//Outer AbstractClass
