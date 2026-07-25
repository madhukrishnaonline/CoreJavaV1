package test;

public class CClass1 implements PClass2
{

	@Override
	public void mk(int x) {
		System.out.println("===CClass mk(x)===");
		System.out.println("X :: "+x);
	}

	@Override
	public void m1() {
		System.out.println("===CClass m1()===");
	}

	@Override
	public void m3()
	{
		System.out.println("===PClass2 m3()===");
		//PClass2.super.m3();
	}
}
