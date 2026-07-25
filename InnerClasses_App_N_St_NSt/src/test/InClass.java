package test;
public class InClass {
	public static int x=20;
	public int y=30;
    public static class IClass1{
    	 public static void mk1() {
    		System.out.println("===Static InnerClass Static Method mk1()===");
            System.out.println("The Value x:"+x);
          //System.out.println("The Value y:"+y);
    	 }//Static method
    	 public void mk2() {
     		System.out.println("===Static InnerClass Non-Static Method mk2()===");
     		System.out.println("The Value x:"+x);
     		//System.out.println("The Value y:"+y);
     	 }//Static method
    }// Static Member InnerClass
    public static void kmk() {
		   System.out.println("===OuterClass Static Method kmk()===");
	   	   System.out.println("The Value x:"+x);
	   	   //System.out.println("The Value y:"+y);
	   	   class Iclass4 {
	   		 public static void mk6() {
	     		System.out.println("===Local InnerClass static Method mk6()===");
	         	System.out.println("The Value x:"+x);
	         	//System.out.println("The Value y:"+y);
	         	   }//Local InnerClass static method
	         		Iclass4 ic4 = new Iclass4();
	         	      
	   	   }//Local InnerClass of Instance
	   }//OuterClass Static method
    public void mk() {
    	System.out.println("===OuterClass Instance Method mk()===");
    	System.out.println("The Value x:"+x);
    	System.out.println("The Value y:"+y);
           class Iclass3{       	           		
        	   public void mk7() {
        		   System.out.println("===Local InnerClass instance Method mk7()===");
               	System.out.println("The Value x:"+x);
               	System.out.println("The Value y:"+y);
        	   }
        	   Iclass3 ic3 = new Iclass3();
        	   ic3.mk7();
        	}//Local InnerClass
    }//OuterClass Instance Method
    public class IClass2{
    	public static void mk3() {
    		System.out.println("===Instance InnerClass Static Method mk4()===");
            System.out.println("The Value x:"+x);
           //System.out.println("The Value y:"+y);
    	 }//Instance method
    	public void mk4() {
     		System.out.println("===Instance InnerClass Non-Static Method mk5()===");
     		System.out.println("The Value x:"+x);
     		System.out.println("The Value y:"+y);
     	 }//Instance method
    }//Instance InnerClass
}//OuterClass
