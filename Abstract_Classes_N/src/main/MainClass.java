package main;

import test.AClass;
import test.EClass;

public class MainClass
{
	public static void main(String[] args)
	{
		System.out.println("*****Normal Inheritance Process*****");
      EClass ac = new EClass();
      ac.mk(111);
      ac.mk(222, 333);
      ac.m1();
      System.out.println("*****Generalization Process*****");
      AClass ec = (AClass)new EClass();
      ec.mk(444);
      ec.mk(555, 666);
	}
}
