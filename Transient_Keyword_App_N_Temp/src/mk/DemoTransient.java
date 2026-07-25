package mk;
import test.*;
import java.util.*;
public class DemoTransient {
	public static void main(String[] args) {	
		Scanner sc = new Scanner(System.in);
		RegisterUserDetails rud = new RegisterUserDetails();
		rud.register(sc);
		DisplayUserDetails dud = new DisplayUserDetails();
		dud.display();
	}
}
