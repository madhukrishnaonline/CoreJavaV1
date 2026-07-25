package main;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class MovingFile 
{
	public static void main(String[] args) 
	{
       try (Scanner sc = new Scanner(System.in)) 
       {
    	   System.out.println("Enter the File Path to Open & Read :: ");
		   String path = new String(sc.nextLine());
		   FileInputStream fis = new FileInputStream(path);
		   System.out.println("Enter the File Name & Path to Move/Write :: ");
		   FileOutputStream fos = new FileOutputStream(new String(sc.nextLine()));
		   int z=0;
		   while((z=fis.read())!=-1)
		   {
      			    fos.write(z);     
		   }
		   System.out.println("File Moved Successfully....");
		   fos.close();
		   fis.close();
	   } //end of try
       catch (FileNotFoundException e) 
       {
		e.printStackTrace();
	   }//end of catch
      catch (IOException e)
      {
		e.printStackTrace();
	  }//end of catch
	}
}
