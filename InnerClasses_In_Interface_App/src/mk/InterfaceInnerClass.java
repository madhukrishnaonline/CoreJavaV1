package mk;
import test.*;
public class InterfaceInnerClass {
	public static void main(String[] args) {
	 Interface.SubClass sc = new Interface.SubClass();
	 sc.mk();
	 AClass ac = new AClass() {
		 //Anonymous InnerClass body
	 };
	 AClass.ASubClass asc = ac.new ASubClass();
	 asc.mk1();
	 AClass.ASubClass2 asc2 = new AClass. ASubClass2();
	 AClass.ASubClass2.mk2();
	}
}
