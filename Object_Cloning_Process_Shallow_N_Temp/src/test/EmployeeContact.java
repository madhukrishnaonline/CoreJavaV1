package test;
public class EmployeeContact extends Object implements Cloneable {
   public String mail;
   public long phoneNo;
   public Object cloning() throws CloneNotSupportedException
   {
	   Object ob2 = null;
	   ob2 = super.clone();
	   return ob2;
   }
}
