package main;

public class StringBuffer2 {

	public static void main(String[] args) {
        StringBuffer sb = new StringBuffer(4);
        System.out.println("Default Capacity :: "+sb.capacity());
        System.out.println("Data :: "+sb.toString());
        System.out.println("Length :: "+sb.length());
        sb.append("Madhu Krishna");
        System.out.println("Capacity :: "+sb.capacity());
        System.out.println("Data :: "+sb.toString());
        System.out.println("Length :: "+sb.length());        
	}
}
