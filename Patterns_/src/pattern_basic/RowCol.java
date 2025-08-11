package pattern_basic;

import java.util.Scanner;

public class RowCol {
	public static void printRow(int row,int col)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
	}
	public static void printCol(int row,int col)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
	}
	public static void printAlpabetsRowChange(int row,int col)
	{
		char ch='a';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				System.out.print(ch+" ");
			}
			ch++;
			System.out.println();
		}
		
	}
	public static void printAlpabetsColChange(int row,int col)
	{
		char ch='a';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				System.out.print(ch++ +" ");
			}
			ch='a';
			System.out.println();
		}
		
	}
	public static void printAlphabets(int row,int col)
	{
		char ch='a';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=col;j++)
			{
				System.out.print(ch++ +" ");
			}
			System.out.println();
		}
		
	}

//    public static void print1_to_9(int row,int col)
//    {
//    	int num=1;
//    	for(int i=1;i<=row;i++)
//    	{
//    		for(int j=1;i<=col;j++)
//    		{
//    			System.out.print(num++  +" ");
//    			
//    		}
//    		System.out.println();
//    	}
//    }

//	public static void print1tonum(int row,int col)
//	{
//		int num=1;
//		for(int i=1;i<=row;i++)
//		{
//			for(int j=1;j<=col;j++)
//			{
//				if(num<10)
//				{
//					System.out.print(num++ +" "+" ");
//				}
//				else
//				{
//					System.out.print(num++ +" ");
//				}
//				
//			}
//			System.out.println();
//		}
//	}
   public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter row value ");
	int row=sc.nextInt();
	System.out.println("Enter col value ");
	int col=sc.nextInt();
	printRow(row,col);
	System.out.println(" -------------- ");
	printCol(row,col);
	System.out.println(" -------------- ");
	printAlpabetsRowChange(row,col);
	System.out.println(" -------------- ");
	printAlpabetsColChange(row,col);
	System.out.println(" -------------- ");
	printAlphabets(row,col);
}
}
