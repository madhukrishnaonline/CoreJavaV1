package mk;
public class DemoWrapper {
	@SuppressWarnings("removal")
	public static void main(String[] args) {
	   Integer i1 = new Integer(111);
	   Integer i2 = new Integer("222");
	   Long l1 = new Long(123456);
	   Long l2 = new Long("7890");
	   char c1 = new Character('c');
	   Double d1 = new Double(555);
	   Double d2 = new Double("666");
	   Boolean bl1 = new Boolean(true);
	   Boolean bl2 = new Boolean("false");
	   Float f1 = new Float(777.9955);
	   Float f2 = new Float("888");
	   Float f3 = new Float(999.9f);
	   Byte b1 = new Byte("7");
	  // Byte b2 = new Byte();
	   Short s1 = new Short("8");
	   //Short s2 = new Short();
	   System.out.println("****Boxing Process****");
	   System.out.println("Integer int:"+i1);
	   System.out.println("Integer string:"+i2);
	   System.out.println("Long l:"+l1);
	   System.out.println("Long string:"+l2);
	   System.out.println("Char ch:"+c1);
	   System.out.println("double d:"+d1);
	   System.out.println("Long str:"+d2);
	   System.out.println("Boolean bl:"+bl1);
	   System.out.println("Boolean str:"+bl2);
	   System.out.println("Float double:"+f1);
	   System.out.println("Float f:"+f2);
	   System.out.println("Float str:"+f3);
	   System.out.println("Byte b:"+b1);
	   System.out.println("Short s:"+s1);
	}
}
