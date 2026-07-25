package test;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class TransLog implements Serializable
{
   private final long hAccNo,bAccNo;
   private final double amount;
   private final Date dateTime;
   
   public TransLog(long hAccNo, long bAccNo, double amount, Date dateTime) 
   {
       this.hAccNo=hAccNo;
       this.bAccNo=bAccNo;
       this.amount=amount;
       this.dateTime=dateTime;
   }

public long gethAccNo() {
	return hAccNo;
}

public long getbAccNo() {
	return bAccNo;
}

public double getAmount() {
	return amount;
}

public Date getDateTime() {
	return dateTime;
}
   
}//OuterClass