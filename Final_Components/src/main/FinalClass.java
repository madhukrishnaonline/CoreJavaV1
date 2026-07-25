package main;

import test.CClass;
import test.FClass;

public final class FinalClass
{
	public static void main(String[] args)
	{
        FClass fc = new CClass(66.6f);
        fc.mk(333);
        fc.mk(555);
        CClass.IFClass ifc = fc.new IFClass();
        ifc.mm();
	} 
}