package test;

public class EmployeeContact implements Cloneable
{
  public String email;
  public long phone;
  
  public String toString()
  {
	  return email+"\t"+phone;
  }
  
  public Object cloning()
  {
	  Object o = null;
	  try {
		o = super.clone();
	} catch (CloneNotSupportedException e) {
		e.printStackTrace();
	}
	  return o;
  }
}
