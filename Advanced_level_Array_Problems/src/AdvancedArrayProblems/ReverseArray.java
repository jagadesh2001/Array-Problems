package AdvancedArrayProblems;

import java.util.Arrays;

public class ReverseArray {
	
	public static void main(String[] args) { 
        int[] a = {1, 2, 3, 4, 5};
        System.out.println("Before Reversing:"+Arrays.toString(a));
    	reverse(a);
    	System.out.println("After Reversing"+Arrays.toString(a));
	}
	
	public static void reverse(int[] x)
	{
		int start=0,end=x.length-1;
		
		while(start<end)
		{
			int temp=x[start];
			x[start]=x[end];
			x[end]=temp;
			start++;
			end--;
			
		}
	}
}
    
