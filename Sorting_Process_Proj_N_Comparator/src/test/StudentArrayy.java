package test;

public class StudentArrayy implements Comparable<Object>
{
   public String rollNo,name,branch;
   public int marks;
   
   public StudentArrayy(String branch, int marks, String name, String rollNo)
   {
	   this.branch=branch;
	   this.marks=marks;
	   this.name=name;
	   this.rollNo=rollNo;
   }
   
   public String toString()
   {
	   return rollNo+"\t"+name+"\t"+branch+"\t"+marks;
   }
   
   @Override
   public int compareTo(Object o)
   {
        StudentArrayy sa = (StudentArrayy)o;
	   int k = rollNo.compareTo(sa.rollNo);
	   if(k==0)
	   {
		   return 0;
	   }
	   else if(k>0)
	   {
		   return 1;
	   }
	   else
	   {
		   return -1;
	   }
   }
}
