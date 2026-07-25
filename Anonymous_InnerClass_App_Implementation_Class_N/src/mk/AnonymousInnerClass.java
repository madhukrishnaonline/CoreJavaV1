package mk;
import test.*;
public class AnonymousInnerClass {
	public static void main(String[] args) {
	  EClass ec = new EClass()
	   {
		  public void mk1(int x) 
		  {
		    	 System.out.println("Anonymous InnerClass Extension");
		    	 System.out.println("The Value x:"+x);
		  }
		  public void mk3(int k) {
			  System.out.println("Anonymous InnerClass Extension");
		   	    System.out.println("The Value k:"+k);
		  }
	  };
	  ec.mk1(111);
	  ec.mk1(333);
	  ec.mk2(222);
	  IClass ic = new IClass()
	  {
		public void kmk(int p) {
			System.out.println("Anonymous Implementation Class");
			System.out.println("The Value p:"+p);
		}
		public void kmk2(int r) {
			System.out.println("Anonymous Implementation Class");
			System.out.println("The Value r:"+r);
		}
	  };
	  ic.kmk(1111);
	  ic.kmk1(2222);
	}
}
