package main;

import test.CClass1;
import test.PClass1;

public class Interface extends CClass1
{
	public static void main(String[] args)
	{
        Interface cc = new Interface();
        cc.m1();
        cc.mk(222);
        cc.m3();
       PClass1.m2();
       //CClass1.a=55;
       cc.m3();
	}
}
