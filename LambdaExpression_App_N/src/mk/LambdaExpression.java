package mk;
import test.IInterface;
public class LambdaExpression {
	public static void main(String[] args) {
	  IInterface itf = (int x)->
	  {
		System.out.println("Lambda Expression");
		System.out.println("The Value x:"+x);
	  };
	  itf.mk(1111);
	  itf.mk1(2222);
	}
}
