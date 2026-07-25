package main;

import com.aray.test.EmployeeDetails;

public class ObjectArray
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
       Object [] o = new Object[3];
       o[0] = new Integer(44);
       o[1] = new String("Madhu Krishna");
       o[2] = new EmployeeDetails
    		          ("mk123", "Madhu", "mk@override", 912149357);
       for(Object s:o)
       {
    	   System.out.println(s.toString());
       }
	}
}
