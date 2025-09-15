package AdvancedArrayProblems;

import java.util.*;

public class RotateRight { 
	static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) { 
    	
    	int[] a = {1, 2, 3, 4, 5};
    	
    	System.out.println("Before Rotating:"+Arrays.toString(a));
    	rotation(a);
    	System.out.println("After Roatation"+Arrays.toString(a));
    }
    
    public static void rotation(int[] x)
    {
    	System.out.print("Enter n:");
    	int n=sc.nextInt();
    	
    	for(int i=0;i<n;i++)
    	{
    		int last=x[x.length-1];
    		for(int j=x.length-1;j>0;j--)
    		{
    			x[j]=x[j-1];
    		}
    		x[0]=last;
    	}
    }
       
}
