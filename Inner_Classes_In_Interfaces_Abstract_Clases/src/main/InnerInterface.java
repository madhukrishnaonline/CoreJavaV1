package main;

import test.AClass;
import test.ITest;

public class InnerInterface
{
	public static void main(String[] args) 
	{
	   System.out.println("****InnerClass in Interface****");
       ITest.Inner in =  new ITest.Inner();
       in.mk();
       System.out.println("****InnerClass in AbstractClass****");
        AClass.inner3.mk1();
        AClass ac = new AClass()
        {
            //Anonymous_InnerClass_With_0_Members_Method_Body      	
  		};
  		AClass.Inner2 in2 = ac.new Inner2();
  		in2.mk();
  		ac.m();
	}
}