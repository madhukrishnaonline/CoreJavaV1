package test;

public class CClass2 extends PClass2
{
  public String str = "Madhu Krishna";
  
  public void mk(int x)
  {
	   System.out.println("===CClass mk(x)===");
	   System.out.println("The Value x :: "+x);
  }
  public void mk()
  {
	   System.out.println("===CClass mk()===");
	   System.out.println("The Value str :: "+this.str);
	   System.out.println("The Value str :: "+super.str);
	   this.mk(111);
	   super.mk(222);
	   super.mk(333, 333);
  }
}
