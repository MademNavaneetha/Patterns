package Project;

public class Sorting
{
   public static int[] sortAscendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if(arr[i]>arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static int[] sortDescendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if(arr[i]<arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static int[] sortOnlyEvenAscendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if( arr[i] %2==0 && arr[j]%2==0 && arr[i]>arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static int[] sortOnlyEvenDescendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if( arr[i] %2==0 && arr[j]%2==0 && arr[i]<arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static int[] sortOnlyOddAscendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if( arr[i] %2==1 && arr[j]%2==1 && arr[i]>arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static int[] sortOnlyOddDescendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if( arr[i] %2==1 && arr[j]%2==1 && arr[i]<arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static boolean primeOrNot(int num)
   {
	   int count=0;
	   for(int i=1;i<=num;i++)
	   {
		   if(num%i==0)
		   {
			   count++;
		   }
	   }
	   return count==2;
   }
   public static int[] sortOnlyPrimeAscendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if(primeOrNot(arr[i]) && primeOrNot(arr[j])&& arr[i]>arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
   public static int[] sortOnlyPrimeDescendingOrder(int[] arr)
   {
	   for(int i=0;i<=arr.length-1;i++)
	   {
		   for(int j=i+1;j<=arr.length-1;j++)
		   {
			   if(primeOrNot(arr[i]) && primeOrNot(arr[j])&& arr[i]<arr[j])
			   {
				   int temp=arr[i];
				   arr[i]=arr[j];
				   arr[j]=temp;
			   }
		   }
	   }
	   return arr;
   }
}
