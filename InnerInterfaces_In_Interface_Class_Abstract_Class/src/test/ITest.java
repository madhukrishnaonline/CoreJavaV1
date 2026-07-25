package test;

public interface ITest 
{
   interface ITest1
   {
	   void abs4();
   }//InnerInterface
   default void mk()
   {
	   interface ITest2
	   {
		   void abs5();
	   }//LocalInterface
	   ITest2 it2 =()->
	   {
		  System.out.println("LocalInterface in Interface");
		  System.out.println("    abs5()");
	   };//AnonymousLocal InnerClass
	   it2.abs5();
   }//Default Methods mk()
}//OuterInterface
