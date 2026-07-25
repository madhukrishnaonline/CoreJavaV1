package test;

public class PClass
{
     public void mk(int x)
     {
    	 System.out.println("===PClass mk(x)===");
    	 System.out.println("The Value x :: "+x);
     }
     public void mk(int x,int y)
     {
    	 this.mk(x);
    	 System.out.println("===Pclass mk(x,y)===");
    	 System.out.println("The Value y :: "+y);
     }
}
