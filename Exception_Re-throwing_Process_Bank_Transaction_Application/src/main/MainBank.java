package main;

import java.util.InputMismatchException;
import java.util.Scanner;

import test.WithDraw;

@SuppressWarnings("serial")
public class MainBank extends Exception
{
	public MainBank(String msg)
	{
		super(msg);
	}
	@SuppressWarnings({ "deprecation", "rawtypes" })
	public static void main(String[] args) 
			throws 
			          ClassNotFoundException, 
			                               InstantiationException, 
			                                            IllegalAccessException 
	{
       Scanner sc = new Scanner(System.in);
       int count = 0;
       mk:
    	   while(true)
    	   {
    		  try
    		  {
    		   System.out.println("Enter Pin No :: ");
       		  int pinNo = sc.nextInt();
       		  Class c = Class.forName("test.PinNo");
       		  test.PinNo pin = (test.PinNo)c.newInstance();
       		  boolean bl = pin.checkPin(pinNo);
       		   if(!bl)
       		   {
       			   MainBank mb = new MainBank("Invalid PinNo....");
       			   throw mb;
       		   }//end of if
       		   System.out.println("Select Transaction Mode :: ");
       		   System.out.println("1.WithDraw\n2.Deposit\n3.CheckBalance");
       		   switch(sc.nextInt())
       		   {
       		   case 1:
       			   System.out.println("Enter the Amount to be WithDrawn :: ");
       			   int a1 = sc.nextInt();
       			   if(!(a1>0 && a1%100==0))
       			   {
       				   MainBank mb = new MainBank("Invalid Amount");
       				   throw mb;
       			   }//end of if
       			   Class c1 = Class.forName("test.WithDraw");
       			   test.WithDraw wd = (test.WithDraw)c1.newInstance();
       			   wd.process(a1);
       			   break mk;
       		   case 2:
       			   System.out.println("Enter Amount to be Deposited :: ");
       			   int a2 = sc.nextInt();
       			   if(!(a2>0 && a2%100==0))
       			   {
       				   MainBank mb = new MainBank("Invalid Amount....");
       				   throw mb;
       			   }//end of if
       			   Class c2 = Class.forName("test.Deposit");
       			   test.Deposit dp = (test.Deposit)c2.newInstance();
       			   dp.process(a2);
       			   break mk;
       		   case 3:
       			   int a3=0;
       			   Class c3 = Class.forName("test.CheckBalance");
       			   test.CheckBalance cb = (test.CheckBalance)c3.newInstance();
       			   cb.process(a3);
       			   break mk;
       			   default:
       				   System.out.println("Invalid Transaction Mode....");
       				   break mk;
       		   }//end of switch
    		  }//end of try
    		  catch(InputMismatchException ime)
    		  {
    			  System.out.println("Enter Integer Values Only.....");
    			  break mk;
    		  }
    		  catch(MainBank mb)
    		  {
    			  System.out.println(mb.getMessage());
    			  if(mb.getMessage().equals("Invalid PinNo"))
    			  {
    				  count++;
        			  if(count==3)
        			  {
        				  System.out.println("Transaction Blocked.....");
        				 break;
        			  }//end of if
    			  }//end of if
    			  break mk;
    		  }//end of catch
    		  catch(WithDraw wd)
    		  {
    			  System.out.println(wd.getMessage());
    			  break mk;
    		  }//end of catch
    	   }//end of while
	}
}
