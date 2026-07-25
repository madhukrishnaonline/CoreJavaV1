package main;

import test.*;

public class Specializationn 
{

	public static void main(String[] args) 
	{
        System.out.println("****Specialization Process using Classes****");
       CClass2 pc = (CClass2)new PClass2();
        pc.m1();
        pc.mk(111);
        pc.mk(222, 333);
	}
}
