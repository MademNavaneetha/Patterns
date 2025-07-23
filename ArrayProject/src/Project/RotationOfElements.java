package Project;

import java.util.Arrays;
import java.util.Scanner;

public class RotationOfElements
{
//    public static int[] leftRotation(int[] arr)
//    {
//    	int temp=arr[0];
//    	for(int i=0;i<=arr.length-2;i++)
//    	{
//    		arr[i]=arr[i+1];
//    	}
//    	arr[arr.length-1]=temp;
//    	return arr;
//    }
    public static int[] leftRotationN(int[] arr,int n)
    {
    	while(n>0)
    	{
    		int temp=arr[0];
        	for(int i=0;i<=arr.length-2;i++)
        	{
        		arr[i]=arr[i+1];
        	}
        	arr[arr.length-1]=temp;
        	n--;
    	}
    	return arr;
    }
    public static int[] rightRotationN(int[] arr,int n)
    {
       while(n>0)
       {
    		int temp=arr[arr.length-1];
        	for(int i=arr.length-1;i>0;i--)
        	{
        		arr[i]=arr[i-1];
        	}
        	arr[0]=temp;
    	   n--;
       }
    	
    	return arr;
    }
//    public static void main(String[] args) {
//    	Scanner sc=new Scanner(System.in);
//		int[] arr= {1,2,3,4,5};
//		System.out.println(Arrays.toString(leftRotation(arr)));
//		System.out.println(Arrays.toString(leftRotation(arr)));
//		System.out.println(Arrays.toString(leftRotation(arr)));
//		System.out.println(Arrays.toString(leftRotation(arr)));
//		System.out.println(Arrays.toString(leftRotation(arr)));
//		System.out.println("--------------------------------------");
//		System.out.println(Arrays.toString(rightRotation(arr)));
//		System.out.println(Arrays.toString(rightRotation(arr)));
//		System.out.println(Arrays.toString(rightRotation(arr)));
//		System.out.println(Arrays.toString(rightRotation(arr)));
//		System.out.println(Arrays.toString(rightRotation(arr)));
//		System.out.println("-------------------------------------");
//		System.out.println("Enter n rotations ");
//		int n=sc.nextInt();
//		System.out.println(Arrays.toString(leftRotationN(arr,n)));
//		System.out.println("-------------------------------------");
//		System.out.println("Enter n rotations ");
//		int n1=sc.nextInt();
//		System.out.println(Arrays.toString(rightRotation(arr,n1)));
//		System.out.println("Enter n rotations ");
//		int n2=sc.nextInt();
//		System.out.println(Arrays.toString(rightRotation(arr,n2)));
//		System.out.println("Enter n rotations ");
//		int n3=sc.nextInt();
//		System.out.println(Arrays.toString(rightRotation(arr,n3)));
//		System.out.println("Enter n rotations ");
//		int n4=sc.nextInt();
//		System.out.println(Arrays.toString(rightRotation(arr,n4)));
//		System.out.println("Enter n rotations ");
//		int n5=sc.nextInt();
//		System.out.println(Arrays.toString(rightRotation(arr,n5)));
//
//
//	}  
}
