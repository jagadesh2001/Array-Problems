package AdvancedArrayProblems;

import java.util.Arrays;

public class PeakElement {
	
	public static void main(String[] args) { 
        int[] a = {1, 3, 20, 4, 1, 50}; 
        
        System.out.println("Before Moving:"+Arrays.toString(a));
        
        for(int i=0;i<a.length;i++)
        {
        	if((i==0 || a[i]>=a[i-1]) && (i==a.length-1 || a[i]>=a[i+1]))
        	{
        		System.out.println("Peak Element is :"+a[i]);
        		return;
        	}
        }
        
    } 

}
