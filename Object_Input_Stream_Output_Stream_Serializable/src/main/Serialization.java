package main;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Date;
import java.util.Scanner;

import test.TransLog;

public class Serialization 
{
	@SuppressWarnings("removal")
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
        try {
        	System.out.println("Enter Home Account No :: ");
        	Long hAccNo = new Long(sc.nextLong());
        	System.out.println("Enter Benificiary Account No :: ");
        	Long bAccNo = new Long(sc.nextLong());
        	System.out.println("Enter the Amount to Transfer :: ");
        	Double amt = new Double(sc.nextDouble());
             TransLog tl = new TransLog(hAccNo, bAccNo, amt, new Date());
			String path = "M:\\Java Files\\obj1.txt";
			FileOutputStream fos = new FileOutputStream(path);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(tl);
			System.out.println("Object Stored Successfully.....");
			fos.close();
			oos.close();
		 } //try
        catch (FileNotFoundException e) 
        {
			e.printStackTrace();
		}//catch
        catch (IOException e) 
        {
			e.printStackTrace();
		}//catch
        sc.close();
	}//Main
}//OuterClass
