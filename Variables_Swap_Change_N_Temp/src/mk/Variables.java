package mk;
public class Variables {
	int a =10;
			static int b=20;
	public static void main(String[] args) {
		Variables v = new Variables();
		System.out.println("b: "+b);
	    System.out.println("a:"+v.a);
		System.out.println("Sum: "+(v.a-(-b)));
		b = b-v.a;
		v.a = b+v.a;
		System.out.println("Swapping...");
		System.out.println("b: "+b);
	    System.out.println("a:"+v.a);
	    System.out.println("Sum: "+(v.a-(-b)));
	    int x = Integer.max(v.a,b);
	    System.out.println("Max Value: "+x);
	}
}
