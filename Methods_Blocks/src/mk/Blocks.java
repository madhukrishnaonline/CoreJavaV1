package mk;

import test.BlockMethods;

public class Blocks {

	public static void main(String[] args) 
	{
		System.out.println("===1st Obj===");
        BlockMethods bm = new BlockMethods();
        BlockMethods.m1();
        bm.m2();
        bm.m2();
        System.out.println("===1st Obj===");
        BlockMethods bm2 = new BlockMethods();
        BlockMethods.m1();
        bm2.m2();
	}
}
