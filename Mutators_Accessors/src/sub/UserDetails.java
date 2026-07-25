package sub;

public class UserDetails {
  private String uId,uName,uPswrd,uAddr,uCity;
  private long uCell;
  
public void setuId(String uId) {
	this.uId = uId;
}
public void setuName(String uName) {
	this.uName = uName;
}
public void setuPswrd(String uPswrd) {
	this.uPswrd = uPswrd;
}
public void setuAddr(String uAddr) {
	this.uAddr = uAddr;
}
public void setuCity(String uCity) {
	this.uCity = uCity;
}
public void setuCell(long uCell) {
	this.uCell = uCell;
}
    public void getUserDetails()
    {
    	System.out.println("===User Details===");
    	System.out.println("User Id :: "+uId);
    	System.out.println("User Name :: "+uName);
    	System.out.println("User Password :: "+uPswrd);
    	System.out.println("User Address :: "+uAddr);
    	System.out.println("User City :: "+uCity);
    	System.out.println("User Cell :: "+uCell);
    }
//  public void setUserDetails(String uId, String uAddr, String uCity, String uPswrd, String uName, long uCell)
//  {
//	  this.uId = uId;
//	  this.uAddr =uAddr;
//	  this.uCity = uCity;
//	  this.uPswrd=uPswrd;
//	  this.uName=uName;
//	  this.uCell=uCell;
//  }
   
}
