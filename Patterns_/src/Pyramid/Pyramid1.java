package Pyramid;

import java.util.Scanner;

public class Pyramid1 
{
	public static void pyramidPattern_Star(int row)
	{
		 int space=row-1;
	     int star=1;
		 for(int i=1;i<=row;i++)
		 {
		    for(int j=1;j<=space;j++)
		    {
		    	System.out.print(" "+" ");
		    }
		    for(int k=1;k<=star;k++)
		    {
		    	System.out.print("*"+" ");
		    }
		    space--;
		    star=star+2;
		    System.out.println();
	     }  
		
	}
	public static void pyramidPatternNumbers(int row)
	{
		int space=row-1;
		int star=1;
		for(int i=1;i<=row;i++)
		{
			int num=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(num++ +" ");
			}
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void pyramidPattern_Char(int row)
	{
		int space=row-1;
		int star=1;
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(ch++ +" ");
			}
			space--;
			star=star+2;
			System.out.println();
		}
		
	}
	public static void patternPyramid_Numbers_(int row)
	{
		int space=row-1;
		int star=1;
		int num=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(num>9)
				{
					System.out.print(num++ +" ");
				}
				else
				{
					System.out.print(num++ +" "+" ");
				}
				
			}
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void patternPyramid_alphabets(int row)
	{
		int space=row-1;
		int star=1;
		char ch='a';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
					System.out.print(ch++ +" ");
			}
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void patternPyramid_alphabets_numbers(int row)
	{
		int space=row-1;
		int star=1;
	   for(int i=1;i<=row;i++)
		{
		   int num=1;
		   char ch='a';
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(i%2==0)
				{
					System.out.print(ch++ +" ");
				}
				else
				{
					System.out.print(num++ +" ");
				}
					
			}
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void patternPyramid_1_0_1(int row)
	{
		int space=row-1;
		int star=1;
	   for(int i=1;i<=row;i++)
		{
		   int count=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(count%2==0)
				{
					System.out.print("0" +" ");
				}
				else
				{
					System.out.print("1" +" ");
				}
				count++;	
			}
		count++;
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void patternPyramid_0_1_0(int row)
	{
		int space=row-1;
		int star=1;
		int count=1;
	   for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(count%2==0)
				{
					System.out.print("0" +" ");
				}
				else
				{
					System.out.print("1" +" ");
				}	
				count++;
			}
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void patternPyramid_A_1(int row)
	{
		int space=row-1;
		int star=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int j=1;j<=star;j++)
			{
				System.out.println();
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		pyramidPattern_Star(row);
		pyramidPatternNumbers(row);
		pyramidPattern_Char(row);
		patternPyramid_Numbers_(row);
		patternPyramid_alphabets(row);
		patternPyramid_alphabets_numbers(row);
		patternPyramid_1_0_1(row);
		patternPyramid_0_1_0(row);
	}
   
}
