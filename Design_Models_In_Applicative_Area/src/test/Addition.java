package test;

public class Addition
{
  public IArithmetic add()
  {
	  IArithmetic ia = (int x,int y)->
	  {
		 return x+y; 
	  };
	  return ia;
  }//OuterClass Method
}//outerClass
