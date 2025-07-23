package Project;

public class EvenAndOdd 
{
     public static void printEven(int[] arr)
     {
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]%2==0)
    		 {
    			 System.out.println(arr[i]);
    		 }
    	 }
     }
     public static int EvenSum(int[] arr)
     {int sum=0;
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]%2==0)
    		 {
    			 sum=sum+arr[i];
    		 }
    	 }
    	 return sum;
     }
     public static int EvenProd(int[] arr)
     {
    	 int prod=1;
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]%2==0)
    		 {
    			 prod=prod*arr[i];
    		 }
    	 }
    	 return prod;
     }
     public static void printOdd(int[] arr)
     {
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]%2==1)
    		 {
    			 System.out.println(arr[i]);
    		 }
    	 }
     }
     public static int oddSum(int[] arr)
     {
    	 int sum=0;
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]%2==1)
    		 {
    			 sum=sum+arr[i];
    		 }
    	 }
    	 return sum;
     }
     public static int oddProd(int[] arr)
     {
    	 int prod=1;
    	 for(int i=0;i<=arr.length-1;i++)
    	 {
    		 if(arr[i]%2==1)
    		 {
    			 prod=prod*arr[i];
    		 }
    	 }
    	 return prod;
     }
}
