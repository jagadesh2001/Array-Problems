package AdvancedArrayProblems;

import java.util.Arrays;

public class TwoSum {
	
	public static void main(String[] args) { 
        int[] a = {15,11,7,2,7}; 
        
        int target=9;
        
        System.out.println("Given Array:"+Arrays.toString(a));
        
        for(int i=0;i<a.length;i++)
        {
        	for(int j=i+1;j<a.length;j++)
        	{
        		if(a[i]+a[j]==target)
        		{
        			System.out.println(a[i]+","+a[j]);
        		}
        	}
        }
        
	}

}
