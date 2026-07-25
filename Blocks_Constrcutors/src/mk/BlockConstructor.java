package mk;

public class BlockConstructor {
  public BlockConstructor()
  {
	  System.out.println("Constructor");
  }
  public void mk()
  {
	  System.out.println("===mk===");
  }
	static
  {
	  System.out.println("Static Block");
  }
	//instance Block
	{
		System.out.println("Instance Block");
	}
	public static void main(String[] args)
	{
		BlockConstructor bc = new BlockConstructor();
		BlockConstructor bc1 = new BlockConstructor();
		bc.mk();
		bc.mk();
	}
}
