package test;

import java.util.Comparator;

public class SortByDate implements Comparator<Object>
{
	   public int compare(Object ob1,Object ob2)
	   {
		   ProductList pl1 = (ProductList)ob1;
		   ProductList pl2 = (ProductList)ob2;
		   int z = pl1.pMfg.compareTo(pl2.pMfg);
		   if(z==0)
		   {
			   return 0;
		   }
		   else if(z>0)
		   {
			   return 1;
		   }
		   else
		   {
			   return -1;
		   }
	   }
	}
