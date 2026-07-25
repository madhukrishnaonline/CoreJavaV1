package test;

public interface PClass2 extends PClass1
{
	abstract void mk(int x);
    void m1();
    
    static void m2()
    {
   	 PClass2.m5();
   	 System.out.println("===PClass2 static m2()===");
    }
    default void m3()
    {
   	 this.m4();
   	 System.out.println("===PClass2 Default m3()===");
    }
    private void m4()
    {
   	 System.out.println("===PClass2 private m4()===");
    }
    private static void m5()
    {
   	 System.out.println("===PClass2 private static m5()===");
    }
}