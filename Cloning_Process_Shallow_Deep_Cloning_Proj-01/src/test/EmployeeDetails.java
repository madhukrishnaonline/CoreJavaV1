package test;

public class EmployeeDetails implements Cloneable
{
   public String name,city,desg;
   public int pin;
   public EmployeeContact empc = new EmployeeContact();
   
   @Override
   public String toString()
   {
	   return name+"\t"+city+"\t"+desg+"\t"+pin;
   }
   
   public Object startCloning()
   {
	   EmployeeDetails emd = null;
	   try 
	   {
          emd = (EmployeeDetails)super.clone();
          emd.empc = (EmployeeContact)emd.empc.cloning();
	  } 
	   catch (CloneNotSupportedException e) 
	   {
		e.printStackTrace();
	  }
	   return emd;
   }
}
