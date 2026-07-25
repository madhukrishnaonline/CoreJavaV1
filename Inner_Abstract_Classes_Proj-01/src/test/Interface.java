package test;

public interface Interface
{
   abstract class IAClass4
   {
	   public abstract void abs4();
   }//Static InnerAbstractClass
   
   default void mad()
   {
	   abstract class IAClass5
	   {
		   abstract void abs5();
	   }//LocalAbstractClass
	   IAClass5 iac5 = new IAClass5()
		{
            public void abs5()
            {
            	System.out.println("===LocalAbstractClass in Interface===");
            	System.out.println("     abs5()");
            }
	   };
	   iac5.abs5();
   }//OuterInterface Method
}//OuterInterface
