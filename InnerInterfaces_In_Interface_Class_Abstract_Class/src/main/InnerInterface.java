package main;

import test.AClass;
import test.AClass.ITest4;
import test.Display;
import test.Display.IInner2;
import test.ITest;

public class InnerInterface {
	public static void main(String[] args) {
		System.out.println("*********InnerInterfaces in Class**********");
		Display.IInner1 ii1 = new Display.IInner1() {
			@Override
			public void abs1() {
				System.out.println("****Static InnerInterface in Class****");
				System.out.println("    abs1()   ");
			}
		};// AnonymousLocal InnerClass
		ii1.abs1();

		Display ds = new Display();
		Display.IInner2 ii2 = new IInner2() {
			public void abs2() {
				System.out.println("****Instance InnerInterface in Class****");
				System.out.println("    abs2()   ");
			}
		};
		ii2.abs2();
		ds.dis();
		
		System.out.println("**********InnerInterfaces in Interface*********");
		ITest.ITest1 it = new ITest.ITest1()
			{
			public void abs4()
			{
				System.out.println("InnerInterface in Interface");
				System.out.println("    abs4()");
			}
		};
		it.abs4();
		ITest it1 = new ITest()
				{
			//Anonymous LocalInnerClass
				};
				it1.mk();
	System.out.println("**********InnerInterfaces in AbstractClass*********");
	AClass.ITest3 it3 = new AClass.ITest3()
	{
		public void abs6()
		{
			System.out.println("Static Interface in AbstractClasses");
			System.out.println("    abs6()");
		}
	};
	it3.abs6();
	AClass ac = new AClass()
	{
		
	};
	AClass.ITest4 it4 = (ITest4)new ITest4()
			{
		        public void abs7()
		        {
		        	System.out.println("InnerInterface in AbstractClass");
		        	System.out.println("     abs7()");
		        }
			};
			it4.abs7();
			ac.concrete();
	}
}