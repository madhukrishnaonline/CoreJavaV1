package main2;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

import test.TransLog;

public class DeSerialization 
{
	try
	{
     String path = "M:\\Java Files\\obj1.txt";
     FileInputStream fis = new FileInputStream(path);
     ObjectInputStream ois = new ObjectInputStream(fis);
      TransLog tl2 = (TransLog) ois.readObject();
      System.out.println("=====Transaction Details=====");
      System.out.println("hAccNo :: "+tl2.gethAccNo());
      System.out.println("bAccNo :: "+tl2.getbAccNo());
      System.out.println("Amount :: "+tl2.getAmount());
      System.out.println("Date Time :: "+tl2.getDateTime());
      ois.close();
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
}