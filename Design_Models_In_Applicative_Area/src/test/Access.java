package test;

public class Access 
{
   public static IComparable getAccess()
   {
	  IComparable ic = new IComparable()
	  {
		  @Override
          public int compare(int x,int y)
          {
        	  if(x>y)
        	  {
        		  System.out.println("Greater Value..."+x);
        		  return x;
        	  }
        	  else
        	  {
        		  System.out.println("Greater Value..."+y);
        		  return y;
        	  }
          }
	  };
	  return ic;
   }//OuterMethod
}//OuterClass
