package test;
public class EmployeeDetails implements Cloneable {
   public String eId,eName,desg,addr;
   public EmployeeContact empc = new EmployeeContact();
   public String toString()
   {
	   return "eId: "+eId+"\neName: "+eName+"\ndesg: "+desg+"\naddr: "+addr+"\nmail: "+empc.mail+"\nphoneNo: "+empc.phoneNo;
   }
   public Object cloning()
   {
	   EmployeeDetails ob1 = null;
	   try {
		 ob1 = (EmployeeDetails) super.clone();
		 ob1.empc = (EmployeeContact)ob1.empc.cloning();
	} catch (CloneNotSupportedException e) {
		e.printStackTrace();
	}
	   return ob1;
   }
}
