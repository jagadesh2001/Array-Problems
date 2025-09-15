package AdvancedArrayProblems;

import java.util.Arrays;

public class FindDuplicates {
	
	 public static void main(String[] args) { 
	        int[] a = {4,3,3,2, 7, 8, 2, 3,2, 1};
	        System.out.println("Given Array:"+Arrays.toString(a));
	        findDuplicates(a);
	 }

	  public static void findDuplicates(int[] x)
	  {
		  for(int i=0;i<x.length;i++)
		  {
			  int count=1;
			  if(x[i]==Integer.MIN_VALUE)
			  {
				  continue;
			  }
			  for(int j=i+1;j<x.length;j++)
			  {
				  if(x[i]==x[j])
				  {
					  x[j]=Integer.MIN_VALUE;
					  count++;
				  }
			  }
			  if(count>1)
			  {
				  System.out.print(x[i]+" ");
			  }
		  }
	  }
      	 
}
