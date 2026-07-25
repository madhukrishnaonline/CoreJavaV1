package test;
public interface IInterface {
 void mk(int x);
 default void mk1(int y) {
	 System.out.println("Concrete Method mk1(y)");
	 System.out.println("The Value y:"+y);
 }
}
