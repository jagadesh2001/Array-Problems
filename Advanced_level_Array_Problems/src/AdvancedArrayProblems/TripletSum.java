package AdvancedArrayProblems;

import java.util.Arrays;

public class TripletSum {
	
	 public static void main(String[] args) { 
	        int[] a = {1, 4, 45, 6, 10, 8}; 
	        int target = 22; 
	        
	        System.out.println("Given Array:"+Arrays.toString(a));
	        
	        Arrays.sort(a);
	        for(int i=0;i<a.length-2;i++)
	        {
	        	for(int j=i+1;j<a.length-1;j++)
	        	{
	        		for(int k=j+1;k<a.length;k++)
	        		{
	        			if(a[i]+a[j]+a[k]==target)
	        			{
	        				System.out.println(a[i]+","+a[j]+","+a[k]);
	        			}
	        		}
	        	}
	        }
	 }

}
