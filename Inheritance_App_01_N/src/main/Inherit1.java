package main;

import test.Methodd;

public class Inherit1 
{

	public static void main(String[] args) 
	{
        Methodd md = new Methodd();//CClass
        md.m1();//PClass Method
        md.m2();//CClass Method
        //md.m1();
        Methodd.mk();//PClass Static Method
	}
}
