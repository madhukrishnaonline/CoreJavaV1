package test;

public interface Transaction 
{
	Balance b = new Balance();
   void process(int amt)  throws Exception;
}
