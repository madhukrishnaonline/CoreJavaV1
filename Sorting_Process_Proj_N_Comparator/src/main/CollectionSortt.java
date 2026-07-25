package main;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import test.ProductList;

public class CollectionSortt 
{
	public static void main(String[] args)
	{
         Vector<ProductList> vector = new Vector<ProductList>();
         vector.add(new ProductList("hp213    ","        mouse             ",599     ,1,"Wed Sep 11 IST 2022"));
         vector.add(new ProductList("dell143  ","     keyboard             ",1999   , 2,"Thu May 01 IST 2023"));
         vector.add(new ProductList("copp019","  copper bottle    ",1200  ,1,"Tue Jun 19 IST 2021"));
         vector.add(new ProductList("real415  ","  realme mobile   ",18000,1,"Fri Jul 24 IST 2022"));
         vector.add(new ProductList("san101   ","    card reader     " ,200   ,6,"Sat Aug 15 IST 2021"));
         vector.add(new ProductList("san150   ","pendrive 128gb",1100  ,1,"Sun Apr 02 IST 2022"));
         Iterator<ProductList> it = vector.iterator();
         System.out.println("==========Befor Sorting Process==========");
         it.forEachRemaining((f)->
         {
        	 System.out.println(f);
         });
         System.out.println("==========After Sorting Process==========");
           Collections.sort(vector);         
           vector.forEach((f)->
           {
        	   System.out.println(f);
           });
           System.out.println("==========Descending Order==========");
           for(int i=vector.size()-1;i>=0;i--)
           {
        	   System.out.println(vector.get(i));
           }
	}
}
