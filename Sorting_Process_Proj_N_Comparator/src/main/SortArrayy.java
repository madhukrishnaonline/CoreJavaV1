package main;

import java.util.Arrays;
import java.util.Spliterator;

import test.StudentArrayy;

public class SortArrayy
{
	public static void main(String[] args)
	{
          StudentArrayy sa[] = new StudentArrayy[4];
         sa[0] = new StudentArrayy("cse",999,"Madhu","1996");
         sa[1] = new StudentArrayy("ece",900,"Krishna","1946");
         sa[2] = new StudentArrayy("eee",890,"Pavan","1986");
         sa[3] = new StudentArrayy("civil",850,"Lokesh","1976");
          System.out.println("==========Student Details========");
          System.out.println("=====Before Sort=====");
          for(StudentArrayy sar:sa)
          {
        	  System.out.println(sar.toString());
          }
          System.out.println("=====After Sort=====");
          Arrays.sort(sa);
          for(StudentArrayy sar:sa)
          {
        	  System.out.println(sar.toString());
          }
          System.out.println("=====Descending Order=====");
          for(int i=sa.length-1;i>=0;i--)
          {
        	  System.out.println(sa[i]);
          }
	}
}
