package mk;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.*;


public class TheSpammer {
	public static void main(String[] args) throws AWTException, InterruptedException {
		int x = 1;
		Robot robot = new Robot();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the  text:");
		String str = sc.nextLine();

		StringSelection ss = new StringSelection(str);
		Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
		cb.setContents(ss, null);

		System.out.println("The Spamming Will Start in 5 Seconds...");
		Thread.sleep(5000);

		while (x <= 1000) {
			Thread.sleep(100);
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.keyRelease(KeyEvent.VK_V);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			x++;
		} // end of loop
		sc.close();
	}//main
}//class