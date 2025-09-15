package AdvancedArrayProblems;

import java.util.Arrays;

public class MajorityElement {
	
	 public static void main(String[] args) { 
	        int[] a = {3, 3, 4, 2, 3, 3, 5}; 
	        System.out.println("Given Array:"+Arrays.toString(a));
	        count(a);
	 }
	 
	 public static void count(int[] x)
	 {
		 int n=x.length;
		 
		 for(int i=0;i<x.length;i++)
		 {
			 int count=0;
			 for(int j=0;j<x.length;j++)
			 {
				 if(x[i]==x[j])
				 {
					 count++;
				 }
			 }
			 
			 if(count>n/2)
			 {
				 System.out.println("Majority :"+x[i]);
				 return;
			 }
		 }
		 
		 System.out.println("No Majority element found");
	 }

}
