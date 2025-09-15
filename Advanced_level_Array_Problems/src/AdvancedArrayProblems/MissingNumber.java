package AdvancedArrayProblems;

import java.util.Arrays;

public class MissingNumber {
	
	public static void main(String[] args) { 
        int[] a = {1, 2, 4, 5, 8};

        System.out.println("Given Array:"+Arrays.toString(a));
        
        int n=a.length+1;
        
        int expectedSum=n*(n+1)/2;//21
        int totalsum=0;
        
        for(int ans : a)
        {
        	totalsum=totalsum+ans;
        }
        
        System.out.println("The Missing Numbers are :"+(expectedSum-totalsum));
	}

}
