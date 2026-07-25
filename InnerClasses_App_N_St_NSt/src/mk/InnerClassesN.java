package mk;
import test.*;
public class InnerClassesN {
	public static void main(String[] args) {
	  InClass.IClass1 ic1 = new InClass.IClass1();
	  InClass.IClass1.mk1();
	  ic1.mk2();
	  InClass in = new InClass();
	  InClass.kmk();
	  in.mk();
	  InClass.IClass2 ic2 = in.new IClass2();
	  InClass.IClass2.mk3();
	  ic2.mk4();
	  
	}
}
