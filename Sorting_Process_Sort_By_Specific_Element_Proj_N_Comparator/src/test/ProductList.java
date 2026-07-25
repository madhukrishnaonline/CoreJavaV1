package test;

public class ProductList 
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
}
