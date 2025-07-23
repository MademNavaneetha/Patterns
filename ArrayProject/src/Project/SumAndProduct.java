package Project;

public class SumAndProduct
{
    public static int sumOfArrayElements(int[] arr)
    {
    	int sum=0;
    	for(int i=0;i<=arr.length-1;i++) 
    	{
    		sum=sum+arr[i];
    	}
    	return sum;
    }
    public static int productOfArrayElements(int[] arr)
    {
    	int prod=1;
    	for(int i=0;i<=arr.length-1;i++) 
    	{
    		prod=prod*arr[i];
    	}
    	return prod;
    }
}
