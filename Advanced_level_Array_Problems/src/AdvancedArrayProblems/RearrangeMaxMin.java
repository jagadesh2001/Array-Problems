package AdvancedArrayProblems;

import java.util.Arrays;

public class RearrangeMaxMin {
	
	public static void main(String[] args) { 
        int[] a = {1, 2, 3, 4, 5, 6}; 
        
        System.out.println("Before Moving:"+Arrays.toString(a));
        
        int left=0,right=a.length-1;
        
        int[] temp=new int[a.length];
        
        int index=0;
        
        boolean flag=true;
        
        while(left<=right)
        {
        	if(flag)
        	{
        		temp[index++]=a[right--];
        	}
        	else
        	{
        		temp[index++]=a[left++];
        	}
        	
        	flag=!flag;
        }
        
        System.out.println("Before Moving:"+Arrays.toString(temp));
        
	}

}
