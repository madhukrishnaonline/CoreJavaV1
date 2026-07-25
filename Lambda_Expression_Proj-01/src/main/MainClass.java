package main;

import test.ITest;

public class MainClass 
{
	public static void main(String[] args) 
	{
        ITest it =(int x)->
        {
        	System.out.println("The Value x :: "+x);
        };
        it.mk(444);
        it.kmk(555);
	}
}
