package test;
public interface IClass {
    void kmk(int p);
    default void kmk1(int q) {
    	System.out.println("Concrete kmk1(q)");
    	System.out.println("The Value q:"+q);
    }
}
