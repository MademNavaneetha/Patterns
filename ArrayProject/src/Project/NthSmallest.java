package Project;

import java.util.Scanner;

public class NthSmallest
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
	   public static void nthSmallest(int [] arr ,int n)
       {
      	 int[] unique=uniqueArr(arr);
      	 int nthSmallest=0;
      	 int index=0;
     	 int visited=Integer.MAX_VALUE;
      	 int count=countOfUniqueElements(arr);
      	 int temp=0;
      	 if(n>=1&&n<=count)
      	 {
      		  temp=n; 
      		while(temp>0)
         	 {
         		 int smallest=visited;
         		 for(int i=0;i<=unique.length-1;i++)
             	 {
             			 if(unique[i]!=visited && unique[i]<smallest)
             			 {
             				 smallest=unique[i];
             				 index=i;
             			 }
             	  }
         	        nthSmallest=smallest;
         			unique[index] =visited;
         			temp--;
         	 }

        	System.out.println(nthSmallest);
      	 }
      	 else
      	 {
      		 System.err.println( n +"th smallest not there in array");
      	 }
      	 
  }
	   public static void main(String[] args) {
	         Scanner sc=new Scanner(System.in);
	         int[] arr= {10,10,10,5,5,3,5,2,1};
	         System.out.println("eneter num");
	         int n=sc.nextInt();
	         nthSmallest(arr,n);
			}
}
