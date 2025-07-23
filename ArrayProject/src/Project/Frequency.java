package Project;

import java.util.Scanner;

public class Frequency
{
  public static void frequencyOfElements(int[] arr)
  {
	  for(int i=0;i<=arr.length-1;i++)
	  {
		  int count=1;
		  if(arr[i]!=Integer.MIN_VALUE)
		  {
			  for(int j=i+1;j<=arr.length-1;j++)
			  {
				  if(arr[i]==arr[j])
				  {
					  count++;
					  arr[j]=Integer.MIN_VALUE;
				  }
				
			  }
			  System.out.println(arr[i] +" frequency "+count);
		}
		 

	  }
  }
}
//public static void main(String[] args) {
//	Scanner sc=new Scanner(System.in);
//	int[] arr= {1,2,3,4,5,3,4,6,7,3};
//	frequencyOfElements(arr);
//}

