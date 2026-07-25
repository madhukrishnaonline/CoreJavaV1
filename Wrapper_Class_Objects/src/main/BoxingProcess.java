/**
 * WrapperClass Boxing Process 
 * ==>The process of making primitive DataTypes available in the form of objects is known as WrapperClasses
 * 
 */
package main;

/**
 * @author krishna
 *
 */
@SuppressWarnings("removal")
public class BoxingProcess 
{
	Integer in = new Integer(65);
	Double db = new Double(456.6543);
	public static void main(String[] args) {
      BoxingProcess bp = new BoxingProcess();
	  System.out.println(bp.in);
      System.out.println(bp.db);
      System.out.println("HashCode Int :: "+bp.in.hashCode());
	System.out.println("HashCode Doub:: "+bp.db.hashCode());
	}
}
