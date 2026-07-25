package main;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;

public class CursorStatements 
{
  @SuppressWarnings("removal")
public static void main(String[] args) 
  {
	  Vector<Character> vector = new Vector<Character>();
	  for(int i=65;i<=90;i++)
	  {
		  char ch = (char)i;
		  vector.add(new Character(ch));
	  }
	  System.out.println("=====Iterator=====");
	  Iterator<Character> it = vector.iterator();
	  while(it.hasNext())
	  {
		  System.out.print(it.next()+" ");
	  }
	  System.out.println("\n=====Listiterator=====");
	  System.out.println("=====Forward Direction=====");
	  ListIterator<Character> li = vector.listIterator();
	  while(li.hasNext())
	  {
		  System.out.print(li.next()+" ");
	  }
	  System.out.println("\n=====BackWard Direction=====");
	  while(li.hasPrevious())
	  {
		  System.out.print(li.previous()+" ");
	  }
	  System.out.println("\n=====Enumeration=====");
	  Enumeration<Character> em = vector.elements();
	  while(em.hasMoreElements())
	  {
		  System.out.print(em.nextElement()+" ");
	  }
	  System.out.println("\n======Spliterator=====");
	  Spliterator<Character> sp = vector.spliterator();
	  sp.forEachRemaining((f)->
	  {
		  System.out.print(f+" ");
	  });
  }
}
