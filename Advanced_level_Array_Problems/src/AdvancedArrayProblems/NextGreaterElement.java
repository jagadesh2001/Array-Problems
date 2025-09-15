package AdvancedArrayProblems;

import java.util.Arrays;

public class NextGreaterElement {
	
	 public static void main(String[] args) { 
	        int[] a = {4, 5, 2, 25};
	        
	        System.out.println("Before Moving:"+Arrays.toString(a));
	        
	        for(int i=0;i<a.length;i++)
	        {
	        	int next=-1;
	        	
	        	for(int j=i+1;j<a.length;j++)
	        	{
	        		if(a[j]>a[i])
	        		{
	        			next=a[j];
	        			break;
	        		}
	        	}
	        	
	        	System.out.print(next+" ");
	        	
	        }
	 }

}
