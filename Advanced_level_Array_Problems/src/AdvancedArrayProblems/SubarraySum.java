package AdvancedArrayProblems;

public class SubarraySum {
	
	public static void main(String[] args) {
		
		 int[] a = {1, 4, 20, 3, 10, 5}; 
	     int target = 33;
	     
	     for(int i=0;i<a.length;i++)
	     {
	    	 int sum=0;
	    	 for(int j=i;j<a.length;j++)
	    	 {
	    		 sum=sum+a[j];
	    		 
	    		 if(sum==target)
		    	 {
		    		 System.out.println(i+" to "+j);
		    		 return;
		    	 }
	    	 }
	    }
		
	}
}
