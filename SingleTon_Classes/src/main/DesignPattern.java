package main;

import test.SingleTon;

public class DesignPattern 
{
	public static void main(String[] args)
	{
		SingleTon st = SingleTon.pattern();
		st.mk();
	}
}
