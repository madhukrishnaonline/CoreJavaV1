package test;

public class EmployeeValues 
{
     public String name,desg;
     public double sal,totSal;
     
     public EmployeeValues(String name, String desg, double sal, double totSal)
     {
    	 this.name=name;
    	 this.desg=desg;
    	 this.sal=sal;
    	 this.totSal=totSal;
     }
     
     public String toString()
     {
    	 return name+"\t"+desg+"\t"+sal+"\t"+totSal;
     }
}
