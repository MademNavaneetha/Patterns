package Project;

import java.util.Scanner;

public class Duplicates
{
     public static void printDuplicates(int[] arr)
     {
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]!=Integer.MIN_VALUE)
    		 {
    			 int count=1;
    			 for(int j=i+1;j<=arr.length-1;j++)
        		 {
    				 if(arr[i]==arr[j])
    				 {
    					 count++;
    					 arr[j]=Integer.MIN_VALUE;
    				 }
        		 }
    			if(count>1)
    			{
    				System.out.println(arr[i]);
    			}
    		 }
    	 }
     }
     public static void printUnique(int[] arr)
     {
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]!=Integer.MIN_VALUE)
    		 {
    			 int count=1;
    			 for(int j=i+1;j<=arr.length-1;j++)
        		 {
    				 if(arr[i]==arr[j])
    				 {
    					 count++;
    					 arr[j]=Integer.MIN_VALUE;
    				 }
        		 }
    			if(count==1)
    			{
    				System.out.println(arr[i]);
    			}
    		 }
    	 }
     }
     public static int[] removeDuplicates(int[] arr)
     {
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]!=Integer.MIN_VALUE)
    		 {
    			 for(int j=i+1;j<=arr.length-1;j++)
        		 {
    				 if(arr[i]==arr[j])
    				 {
    					 arr[j]=Integer.MIN_VALUE;
    				 }
        		 }
    		 }
    	 }
    	 return arr;
     }
     public static void removeDuplicatesPrint(int[] array)
     {
    	 int[] arr=removeDuplicates(array);
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]!=Integer.MIN_VALUE)
    		 {
    			 System.out.println(arr[i]);
    		 }
    	 }
     }
}
     
//     public static void main(String[] args) {
//         
//      	Scanner sc=new Scanner(System.in);
//  		int[] arr= {0,0,2,2,4,4,4,4,1,2,3};
//  		removeDuplicatesPrint(arr);
//  		 printUnique(arr);
//         System.out.println("=============");
//           printDuplicates(arr);
//           System.out.println("=============");
          
//		}
     

