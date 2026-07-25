package main;

import java.util.Scanner;

import test.CheckPin;
import test.Transaction;

public class MainBank 
{
	public static void main(String[] args) 
	{
       Scanner sc = new Scanner(System.in);
       int count =0;
       mk:
       while(true)
       {
    	   System.out.println("Enter Pin No :: ");
           int pinNo = sc.nextInt();
           CheckPin cp = new CheckPin();   
           boolean bl = cp.verify(pinNo);
           if(bl)
           {
        	   System.out.println("Select the Transaction Mode :: ");
        	   System.out.println("1.WithDraw\n2.Deposit\n3.CheckBalance");
        	   switch(sc.nextInt())
        	   {
        	   case 1:
        		   System.out.println("Enter the amount to be WithDrawn :: ");
        		   int a1 = sc.nextInt();
        		   if(a1>0 && a1%100==0)
        		   {
        			   Transaction wd = new Transaction()
            		   {
            			  public void process(int amt)
            			  {
            				 if(amt<b.bal)
            				 {
            				  System.out.println("Amount Withdrawn :: "+amt);
               				  b.bal = b.bal-amt;
               				  System.out.println("Remaining Balance :: "+b.getBalance());
               				  System.out.println("Transaction Successfully Completed....");
            				 }//end of if
            				 else
            				 {
            					 System.out.println("Insufficient Funds....");
            				 }
            			  }
            		   };
            		   wd.process(a1);
        		   }//end of if
        		   else
        		   {
        			   System.out.println("Invalid Amount....");
        		   }
        		   break mk;
        	   case 2:
        		     System.out.println("Enter the Amount to be Deposited");
        		     int a2 = sc.nextInt();
        		     if(a2>0 && a2%100==0)
        		     {
        		    	 Transaction dp = new Transaction()
        		    	 {
        		    		public void process(int amt)
        		    		{
        		    			System.out.println("Amount Deposited :: "+amt);
        		    			b.bal = b.bal+amt;
        		    			System.out.println("Current Balance :: "+b.getBalance());
        		    			System.out.println("Transaction Completed Successfullt...");
        		    		}
        		   		 };
        		   		 dp.process(a2);
        		     }//end of if
        		     else
        		     {
        		    	 System.out.println("Invalid Amount....");
        		     }
        		   break mk;
        	   case 3:
        		    int amt=0;
                        Transaction cb = new Transaction()
                        {
                        	public void process(int amt)
                        	{
                        		System.out.println("Current Balance :: "+b.getBalance());
                        		System.out.println("Transaction Completed Successfully...");
                        	}
                        };
                        cb.process(amt);
        		   break mk;
        		   default:
        			   System.out.println("Invalid Transaction Mode....");
        			   break;
        	   }//end of switch
           }//end of if
           else
           {
        	   System.out.println("Invalid Pin No....");
        	   count++;
           }
           if(count==3)
           {
        	   System.out.println("Transaction Blocked....");
        	   break;
           }
       }//end of loop
	}
}