 package com.aray.test;

public class EmployeeDetails 
{
  public String eId,eName,epswd;
  public long phone;
	public EmployeeDetails(String eId, String eName, String epswd, long phone) {
       this.eId=eId;
       this.eName=eName;
       this.epswd=epswd;
       this.phone=phone;
	}
	public String toString()
	{
		System.out.println("===Employee Details===");
		return "eId :: "+eId+
			         	"\neName :: "+eName+
				            "\nPassword :: "+epswd+
				                "\nPhone :: "+phone;
	}
}