package main;

import test.Display;
import test.Statement;

public class MethodReferences 
{
	public static void main(String[] args) 
	{
		/*Abstract Method of Functional Interface Statement is 
		            Attached with Constructor_Body of a Class without any Reference*/
        Statement stmt = Display :: new;
        stmt.statement(222);
        
        /*Abstract Method of Functional Interface Statement is 
        Attached with Instance_Method_Body of a Class without any Reference*/
        Display dis = new Display(111);
        Statement stmt2 = dis :: m1;
        stmt2.statement(444);
        
        /*Abstract Method of Functional Interface Statement is 
        Attached with Static_Method_Body of a Class without any Reference*/
        Statement stmt3 = Display :: m2;
        stmt3.statement(999);
	}
}
