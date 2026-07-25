package main;

import test.AbstractClasss;
import test.Classs;
import test.Interface;

public class MainClass {
	public static void main(String[] args) {
		System.out.println("**********InnerAbstractClasses in Class*********");
		Classs.IAClass2 iac = new Classs.IAClass2() {
			public void abs2() {
				System.out.println("===InnerAbstractClass static in Class===");
				System.out.println("   abs2()");
			}
		};
		iac.abs2();
		Classs c1 = new Classs();
		Classs.IAClass1 iac1 = c1.new IAClass1() {
			public void abs1() {
				System.out.println("===InnerAbstractClass Instance in Class===");
				System.out.println("   abs2()");
			}
		};
		iac1.abs1();
		Classs.mk();

		System.out.println("**********InnerAbstractClasses in Interface*********");
		Interface.IAClass4 iac4 = new Interface.IAClass4()
		{
			public void abs4()
			{
                  System.out.println("InnerAbstractClass Static in Interface");
                  System.out.println("    abs4()");
			}
		};
		iac4.abs4();
		Interface ic = new Interface()
				{
			
				};
				ic.mad();
				
	System.out.println("**********InnerAbstractClasses in AbstractClass*********");
				AbstractClasss.IAClass6 iac6 = new AbstractClasss.IAClass6()
				{
					public void abs6()
					{
						System.out.println("===Static InnerAbstractClass in AbstractClass");
						System.out.println("   abs6()");
					}
			};
			iac6.abs6();
			AbstractClasss ab = new AbstractClasss()
					{
				
					};
					AbstractClasss.IAClass7 iac7 = ab.new IAClass7()
							{
						public void abs7()
						{
							System.out.println("===Instance InnerAbstractClass in AbstractClass");
							System.out.println("   abs7()");
						}
							};
							iac7.abs7();
							AbstractClasss.mk();
	}
}
