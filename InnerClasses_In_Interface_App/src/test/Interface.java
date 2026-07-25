package test;
public interface Interface {
	int a=20;
    int b=30;
    public class SubClass {
      public void mk() {
        System.out.println("===InnerClass Static Method mk()===");
        System.out.println("The Value a:"+a);
        System.out.println("The Value b:"+b);
    	}//Static method InnerClass
    }// Instance innerClass
}//outer Interface
