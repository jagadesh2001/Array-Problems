package AdvancedArrayProblems;

import java.util.Arrays;

public class MoveZeros {
	
	 public static void main(String[] args) { 
	        int[] a = {0, 1, 0, 3, 12};
	        System.out.println("Before Moving:"+Arrays.toString(a));
	        
	        int n=0;
	        
	        for(int num : a)
	        {
	        	if(num!=0)
	        	{
	        		a[n++]=num;
	        	}
	        }
	        
	        while(n<a.length)
	        {
	        	a[n++]=0;
	        }
	        
	        System.out.println("After Moving :"+Arrays.toString(a));
	 }

}
