package test;

public class CheckPin
{
  public boolean verify(int pin)
  {
	  return switch(pin)
	  {
	  case 8978 : yield true;
	  case 9121 : yield true;
	  case 9908 : yield true;
	  default :yield false;
	  };
  }
}