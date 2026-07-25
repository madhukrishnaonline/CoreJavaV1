package test;

public class ProductList implements Comparable<Object>
{
   public final String pCode,pName;
   public final float pPrice;
   public final int pQty;
   public final String pMfg;
   
   public ProductList(String pCode, String pName, float pPrice, int pQty, String pMfg)
   {
	   this.pCode=pCode;
	   this.pName=pName;
	   this.pPrice=pPrice;
	   this.pQty=pQty;
	   this.pMfg=pMfg;
   }
   
   public String toString()
   {
	   return pCode+"\t"+pName+"\t"+pPrice+"\t"+pQty+"\t"+pMfg;
   }
   
   public int compareTo(Object o)
   {
	   ProductList pl = (ProductList)o;
	   int k = pCode.compareTo(pl.pCode);
	   if(k==0)
	   {
		   return 0;
	   }
	   else if(k>0)
	   {
		   return 1;
	   }
	   else
	   {
		   return -1;
	   }
   }
}
