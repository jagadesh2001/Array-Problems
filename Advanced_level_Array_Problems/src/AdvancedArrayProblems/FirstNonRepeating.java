package AdvancedArrayProblems;

import java.util.Arrays;

public class FirstNonRepeating {
	
	public static void main(String[] args) { 
        int[] a = {4, 5, 1, 2, 0, 4};
        
        System.out.println("Given Array:"+Arrays.toString(a));
        solve(a);
        
	}
	
	public static void solve(int[] x)
	{
		for(int i=0;i<x.length;i++)
		{
			boolean unique=true;
			
			for(int j=0;j<x.length;j++)
			{
				if(i!=j && x[i]==x[j])
				{
					unique=false;
					break;
				}
			}
			if(unique)
			{
				System.out.println("Unique Element"+x[i]);
				return;
			}
		}
		
		System.out.println("No Unique Element found");
	}

}
