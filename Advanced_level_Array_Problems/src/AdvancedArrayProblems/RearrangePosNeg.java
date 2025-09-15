package AdvancedArrayProblems;

import java.util.Arrays;

public class RearrangePosNeg {
	
	 public static void main(String[] args) { 
	        int[] a = {2, 3, -4, -1, 6, -9}; 
	        
	        System.out.println("Before Moving:"+Arrays.toString(a));
	        
	        int posindex=0,negindex=1;
	        
	        int[] temp=new int[a.length];
	        
	        for(int num : a)
	        {
	        	if(num>=0 && posindex<a.length)
	        	{
	        		temp[posindex]=num;
	        		
	        		posindex=posindex+2;
	        	}
	        	else if(num<0 && negindex<a.length)
	        	{
	        		temp[negindex]=num;
	        		
	        		negindex=negindex+2;
	        	}
	        }
	        
	        System.out.println("Before Moving:"+Arrays.toString(temp));
	 }

}
