package main;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Vector;

import test.ProductList;
import test.SortByCode;
import test.SortByDate;
import test.SortByName;

public class ListSorting 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
       Vector<ProductList> vector = new Vector<ProductList>();
       vector.add(new ProductList("hp213    ","        mouse             ",599     ,1,"2022 Wed Sep 11 "));
       vector.add(new ProductList("dell143  ","     keyboard             ",1999   , 2,"2023 Thu May 01"));
       vector.add(new ProductList("copp019","  copper bottle    ",1200  ,1,"2021 Tue Jun 19 "));
       vector.add(new ProductList("real415  ","  realme mobile   ",18000,1,"2022 Fri Jul 24 "));
       vector.add(new ProductList("san101   ","    card reader     " ,200   ,6,"2021 Sat Aug 15 "));
       vector.add(new ProductList("san150   ","pendrive 128gb",1100  ,1,"2022 Sun Apr 02 "));
       Iterator<ProductList> it = vector.iterator();
       System.out.println("==========Befor Sorting Process==========");
       it.forEachRemaining((f)->
       {
      	 System.out.println(f);
       });
       System.out.println("=====Sort By=====");
       System.out.println("1.SortByCode\n2.SortByName\n3.SortByDate");
       switch(new Integer(sc.nextInt()))
       {
       case 1:
    	   System.out.println("=====SortByCode=====");
    	   SortByCode sbc = new SortByCode();
    	    vector.sort(sbc);
    	    vector.forEach((f)->
    	    {
    	    	System.out.println(f);
    	    });
    	   break;
       case 2:
    	   System.out.println("=====SortByName=====");
    	   SortByName sbn = new SortByName();
    	    vector.sort(sbn);
    	    vector.forEach((s)->
    	    {
    	    	System.out.println(s);
    	    });
    	   break;
       case 3:
    	   System.out.println("=====SortByDate=====");
    	   SortByDate sbd = new SortByDate();
    	    vector.sort(sbd);
    	    vector.forEach((fe)->
    	    {
    	    	System.out.println(fe);
    	    });
    	   break;
    	   default:
    		   System.out.println("Invalid Choice......");
       }
	}
}
