package test;

public class CheckPinNo 
{
  public boolean checkPinNo(String pinNo)
  {
	  return switch(pinNo)
	  {
	    case "6287":  yield true;
	    case "8978": yield true;
	    case "9121": yield true;
	    default: yield false;
	  };
  }
}
