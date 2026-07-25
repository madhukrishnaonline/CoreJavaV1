package test;

public class CClass extends PClass
{
	 public void mk(int x,int y,int z)
     {
		 super.mk(x,y);
		 System.out.println("===CClass mk(x,y,z)===");
    	 System.out.println("The Value z :: "+z);
     }
	 public void mk(int x,int y,int z,int k)
     {
		 this.mk(x, y, z);
    	 System.out.println("===CClass mk(x,y,z,k)===");
    	 System.out.println("The Value k :: "+k);
     }
}
