package test;

public abstract class AbstractClasss 
{
	public static abstract class IAClass6
	  {
		  public abstract void abs6();
	  }//InnerAbstractClass Instance
	  
	  public abstract class IAClass7
	  {
		  public abstract void abs7();
	  }//InnerAbstractClass Static
	  
	  public static void mk()
	  {
		   abstract class IAClass8
		   {
			   abstract void abs8();
		   }//LocalAbstract Class
		   IAClass8 iac8 = new IAClass8()
			{
			   public void abs8()
			   {
				   System.out.println("===LocalAbstractClass in Class===");
				   System.out.println("    abs8()");
			   }
			 };
			 iac8.abs8();
	  }//OuterClass Static Method
}
