package main;

import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;

import test.EmployeeValues;

public class EmployeeMap 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
         Scanner sc = new Scanner(System.in);
         Map<String,EmployeeValues> map = null;
         String name=null;
         while(true)
         {
        	 System.out.println("Implementation of Map<k,v>");
        	 System.out.println("1.HashMap<K,V>\n2.LinkedHashMap<K,V>\n3.TreeMap<K,V>\n4.Hashtable<K,V>\n5.exit");
        	 switch(new Integer(Integer.parseInt(sc.nextLine())))
        	 {
        	 case 1:
        		 map = new HashMap<String,EmployeeValues>();
        		 name="HashMap<K,V>";
        		 break;
        	 case 2:
        		 map = new LinkedHashMap<String,EmployeeValues>();
        		 name="LinkedHashMap<K,V>";
        		 break;
        	 case 3:
        		 map = new TreeMap<String,EmployeeValues>();
        		 name = "TreeMap<K,V>";
        		 break;
        	 case 4:
        		 map = new Hashtable<String,EmployeeValues>();
        		 name = "Hashtable<K,V>";
        		 break;
        	 case 5:
        		 System.out.println("Operations stopped on Map");
        		 System.exit(0);
        		 break;
        	   default:
        		   System.out.println("Invalid Selection....");
        	 }//end of switch
        	 System.out.println("Operations on "+name);
        	 mk:
        	 while(true)
        	 {
        		 System.out.println("====Choice====");
        		 System.out.println("1.put<k,v>\n2.remove(obj)\n3.get(obj)\n4.keySet\n5.values\n6.exit");
        		 switch(new Integer(Integer.parseInt(sc.nextLine())))
        		 {
        		 case 1:
        			 System.out.println("Enter Employee Id :: ");
        			 String id = new String(sc.nextLine());
        			 System.out.println("Enter Employee Name :: ");
        			 String ename = new String(sc.nextLine());
        			 System.out.println("Enter Employee Designation :: ");
        			 String desg = new String(sc.nextLine());
        			 System.out.println("Enter Employee Salary :: ");
        			 Double sal = new Double(Double.parseDouble(sc.nextLine()));
        			 Double totSal = sal*12;
        			 map.put(id, new EmployeeValues(ename,desg,sal,totSal));
        			 System.out.println("Employee Details Added Successfully.....");
        			 map.forEach((k,v)->
        			 {
        				 System.out.println(k+"\t"+v);
        			 });
        			 break;
        		 case 2:
        			 if(map.isEmpty())
        			 {
        				 System.out.println("Map is Empty....");
        			 }//end of if
        			 else
        			 {
        				 System.out.println("Enter the Id to remove :: ");
        				 String id1 = new String(sc.nextLine());
        				  if(map.containsKey(id1))
        				  {
        					  map.remove(id1);
        					  System.out.println("Id Removed Successfully....."+id1);
        					  map.forEach((f,e)->
        					  {
        						 System.out.println(f+"\t"+e);
        					  });
        				  }
        				  else
        				  {
        					  System.out.println("No Id Found.....");
        				  }
        			 }//end of else
        			 break;
        		 case 3:
        			 if(map.isEmpty())
        			 {
        				 System.out.println("Map is Empty....");
        			 }//end of if
        			 else
        			 {
        				 System.out.println("Enter the Id to get :: ");
        				 String id2 = new String(sc.nextLine());
        				 if(map.containsKey(id2))
        				 {
        					 System.out.println(map.get(id2));
        				 }//
        				 else
        				 {
        					 System.out.println("No Id Found....");
        				 }
        			 }//end of else
        			 break;
        		 case 4:
        			 if(map.isEmpty())
        			 {
        				 System.out.println("Map is Empty....");
        			 }//end of if
        			 else
        			 {
        				 Set<String> st= map.keySet();
        				 st.forEach((fer)->
        				 {
        					 System.out.println(fer);
        				 });
        			 }//end of else
        			 break;
        		 case 5:
        			 if(map.isEmpty())
        			 {
        				 System.out.println("Map is Empty....");
        			 }//end of if
        			 else
        			 {
        				Collection<EmployeeValues> cln = map.values();
        				cln.forEach((fer)->
        				{
        					System.out.println(fer);
        				});
        			 }//end of else
        			 break;
        		 case 6:
        			 System.out.println("Operations stopped on "+name);
        			 break mk;
        			 default:
        				 System.out.println("Invalid Choice.....");
        		 }//end of switch
        	 }//end of loop
         }//end of loop
	}
}
