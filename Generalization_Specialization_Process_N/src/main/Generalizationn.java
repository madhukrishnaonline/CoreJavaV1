package main;

import test.*;

public class Generalizationn 
{
	public static void main(String[] args) 
	{
		System.out.println("****Generalization Process using Interface****");
		ITest1 it = new IClass1();
		it.mk(111);
		it.mk(111, 222);
//		it.m1(333);  ==>Error
		System.out.println("****Generalization Process using Classes****");
		PClass2 pc = new CClass2();
		//Upcasting Process or widening Process or Implicit Process 
		pc.mk(333, 444);
		//pc.m1();
	}
}
