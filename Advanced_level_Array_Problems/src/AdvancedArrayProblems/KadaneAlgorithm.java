package AdvancedArrayProblems;

import java.util.Arrays;

public class KadaneAlgorithm {
	
	 public static void main(String[] args) { 
	        int[] a = {-2, -3, 4, -1, -2, 1, 5, -3}; 
	        System.out.println("Given Numbers :"+Arrays.toString(a));
	        
	        Arrays.sort(a);
	        
	        int maxsum=a[0];
	        int currsum=0;
	        
	        for(int num : a)
	        {
	        	currsum=currsum+num;
	        	
	        	if(currsum>maxsum)
	        	{
	        		maxsum=currsum;
	        	}
	        	
	        	if(currsum<0) {
	        		currsum=0;
	        	}
	        }
	        
	        System.out.println("Maximum Sub-Array is :"+maxsum);
	        
	 }

}
