package test;

public interface PClass1
{
	 int a = 0;
	 
	abstract void mk(int x);
     void m1();
     
     static void m2()
     {
    	 PClass1.m5();
    	 System.out.println("===PClass static m2()===");
     }
     default void m3()
     {
    	 this.m4();
    	 System.out.println("===PClass Default m3()===");
     }
     private void m4()
     {
    	 System.out.println("===PClass private m4()===");
     }
     private static void m5()
     {
    	 System.out.println("===PClass private static m5()===");
     }
}