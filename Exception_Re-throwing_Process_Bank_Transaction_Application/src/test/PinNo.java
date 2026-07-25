package test;

public class PinNo
{
   public boolean checkPin(int pinNo)
   {
	   return switch(pinNo)
		{
	   case 8978:yield true;
	   case 9121: yield true;
	   case 9908:yield true;
	   default:yield false;
	   };
   }
}
