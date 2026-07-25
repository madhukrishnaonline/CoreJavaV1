package main;

public class MaltiThread 
{
	public static void main(String[] args) 
	{
  		 
  		Thread t1 = new Thread(()->
        {
  		 for(int i=1;i<=5;i++)
         	 {
         		 System.out.println("Registration for "+Thread.currentThread().getName());
      	  try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}//catch
         	 }//end of loop
	 });
	 
  		Thread t2 = new Thread(()->
        {
      	 for(int i=1;i<=5;i++)
      	 {
      		 System.out.println("Login for "+Thread.currentThread().getName());
      	  try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}//catch
      	 }//end of loop
        });
  		
  		t1.setName("User-1");
  		t2.setName("User-2");
  		
  		t1.start();
  		t2.start();
	}
}
