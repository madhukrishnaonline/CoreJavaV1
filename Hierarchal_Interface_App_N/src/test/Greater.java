package test;

public class Greater implements IComparable
{
  public int compare(int x,int y)
  {
	  if(x>y)
	  {
		  System.out.println("Greater Number :: "+x);
		  return x;
	  }
	  else
	  {
		  System.out.println("Greater Number :: "+y);
		  return y;
	  }
  }
}
