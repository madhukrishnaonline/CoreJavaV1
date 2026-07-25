package test;

public class PConstructor
{
	public String uId,uName,uPswd;
     public PConstructor(String uId, String uName, String uPswd)
     {
    	 this.uId = uId;
    	 this.uName = uName;
    	 this.uPswd = uPswd;
     }
     public String toString()
 	{
 		return "uId"+uId+"uName"+uName+"uPswd"+uPswd;
 	}
}
