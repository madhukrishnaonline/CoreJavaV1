package main;

import java.util.Scanner;
import java.util.Vector;

public class VectorClass 
{
  @SuppressWarnings("removal")
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	Vector<Integer> vr = new Vector<Integer>();
	try(sc;)
	{
		try
		{
               vr.add(new Integer(55));
               vr.add(new Integer(66));
               vr.add(new Integer(77));
               vr.add(new Integer(88));
               vr.add(new Integer(99));
               System.out.println(vr);
               System.out.println("Element At 3:: "+vr.elementAt(3));
               System.out.println("First Element :: "+vr.firstElement());
               System.out.println("Last Element :: "+vr.lastElement());
               vr.setElementAt(new Integer(11), 0);
               System.out.println("Set Element at :: "+vr);
               vr.removeElementAt(0);
               System.out.println("remove element at :: "+vr);
               vr.insertElementAt(new Integer(33), 0);
               System.out.println("insert element at  :: "+vr);
               vr.removeAllElements();
               System.out.println("elements removed :: "+vr);
               System.out.println(vr.size());
		}//end of try
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}//end of try-with-resource
}
}
