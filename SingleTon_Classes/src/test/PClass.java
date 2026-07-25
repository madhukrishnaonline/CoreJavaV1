package test;

public class PClass 
{
    private class PClass2
    {
    	private void pMethod() 
    	{
		  System.out.println("==pMethod()==");	
		}
    }//PrivateInnerClass
    public  PClass2 getData()
    {
    	PClass2 pc = new PClass2();
    	pc.pMethod();
    	return pc;
    }//OuterClass Method
}//OuterClass
