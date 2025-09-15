package AdvancedArrayProblems;

import java.util.Arrays;

public class TrappingRainwater {
	
	 public static void main(String[] args) { 
	        int[] height = {3, 0, 2, 0, 4}; 
	        
	        System.out.println("Given Numbers :"+Arrays.toString(height));
	        
	        int n=height.length;
	        
	        int water=0;
	        
	        for(int i=0;i<n;i++)
	        {
	        	int leftmax=height[i];
	        	
	        	for(int j=0;j<i;j++)
	        	{
	        		leftmax=Math.max(leftmax, height[j]);
	        	}
	        	
	        	int rightmax=height[i];
	        	
	        	for(int j=i+1;j<n;j++)
	        	{
	        		rightmax=Math.max(rightmax,height[j]);
	        	}
	        	
	        	water=water+Math.min(leftmax, rightmax)-height[i];
	        }
	        
	        System.out.println("After finding :"+water);
	        
	    }

}
