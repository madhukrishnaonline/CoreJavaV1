package main;

public class ConstantPool
{
	public static void main(String[] args) 
	{
        String s1 = "Madhu";
        String s2 = "Madhu";
        if(s1==s2)
        {
        	System.out.println("Strings are Equal....");
        }
        else
        {
        	System.out.println("Strings are not Equal...");
        }
        String s3 = new String("Krishna");
        String s4 = new String("Mad");
        if(s3==s4)
        {
        	System.out.println("Strings are equal...");
        }
        else
        {
        	System.out.println("Strings are not Equal...");
        }
        System.out.println("s1  :: "+s1.hashCode());
        System.out.println("s2 :: "+s2.hashCode());
        System.out.println("s3 :: "+s3.hashCode());
        System.out.println("s4 :: "+s4.hashCode());
	}
}
