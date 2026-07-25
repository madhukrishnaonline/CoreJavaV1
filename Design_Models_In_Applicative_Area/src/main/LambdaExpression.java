package main;

import test.Addition;
import test.IArithmetic;

public class LambdaExpression
{
	public static void main(String[] args) 
	{
		Addition ad = new Addition();
         IArithmetic ia = ad.add();          
         System.out.println("Addition of Two Numbers :: "+ia.calculate(77, 88));
	}
}
