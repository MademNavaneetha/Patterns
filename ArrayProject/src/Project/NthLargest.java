package Project;

import java.util.Scanner;

public class NthLargest
{ 
	
	     public static int[] replaceDuplicates(int[] arr)
	     {
	    	 int visited=Integer.MIN_VALUE;
	    	 for(int i=0;i<=arr.length-1;i++)
	    	 {
	    		 if(arr[i]!=visited)
	    		 {
	    			 for(int j=i+1;j<=arr.length-1;j++)
		    		 {
		    			 if(arr[i]==arr[j])
		    			 {
		    				 arr[j]=visited;
		    			 }
		    		 }
	    		 }	
	    	 }
	    	 return arr;
	     }
	     public static int countOfUniqueElements(int [] arr)
		  {
			  int [] replacedArr=replaceDuplicates(arr);
			  int count=0;
			  for(int i=0;i<=replacedArr.length-1;i++)
			  {
				  if(replacedArr[i]!=Integer.MIN_VALUE)
				  {
					  count++;
				  }
			  }
			  return count;
		  }
		  public static int[] uniqueArr(int[] arr)
		  {
			  int[] arrReplaced=replaceDuplicates(arr);
			  int count=countOfUniqueElements(arrReplaced);
			  int [] unique=new int [count];
			  int index=0;
			  for(int i=0;i<=arrReplaced.length-1;i++)
			  {
				  if(arrReplaced[i]!=Integer.MIN_VALUE)
				  {
					  unique[index++]=arrReplaced[i];
				  }
			  }
			  return unique;
		  }
		   public static void nthLargest(int [] arr ,int n)
	       {
	      	 int[] unique=uniqueArr(arr);
	      	 int nthLargest=0;
	      	 int index=0;
	      	 int count=countOfUniqueElements(arr);
	      	 int temp=0;
	      	 if(n>=1&&n<=count)
	      	 {
	      		  temp=n; 
	      		while(temp>0)
	         	 {
	         		 int largest=0;
	         		 for(int i=0;i<=unique.length-1;i++)
	             	 {
	             			 if( unique[i]>largest)
	             			 {
	             				largest=unique[i];
	             				 index=i;
	             			 }
	             	  }
	         	     	nthLargest=largest;
	         			unique[index] =0;
	         			temp--;
	         	 }

	        	System.out.println(nthLargest);
	      	 }
	      	 else
	      	 {
	      		 System.err.println( n +"th largest not there in array");
	      	 }
	      	 
	  }
         public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         int[] arr= {10,10,10,5,5,3,5,2,1};
         System.out.println("eneter num");
         int n=sc.nextInt();
         nthLargest(arr,n);
		}
}

