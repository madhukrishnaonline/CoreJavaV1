package test;

public class Designation 
{
   public boolean verify(String desg)
   {
	   return switch(desg)
	   {
	   case "SE" : yield true;
	   case "MD":yield true;
	   case "SM":yield true;
	   default:yield false;
	   };
   }
}
