package Pyramid;

import java.util.Scanner;

public class MirrorPalindromePyramid
{
	public static void printPalindromicMirrorPyramid(int row)
	{
		int space =row-1;
		int star =1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			int n=i;
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print( n-- +" ");
				}
				else
				{
					System.out.print( n++ +" ");
				}
			}
			space--;
			star=star+2;
			System.out.println();
		}
	}
	public static void reverseMirrorPyramid(int row)
	{
		int space=0;
		int star=row*2-1;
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
			space=space+1;
			star=star-2;
			System.out.println();
		}
	}
	public static void reverseMirrorPyramidRowConst(int row)
	{
		int space=0;
		int star=row*2-1;
		int num=row;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(num+" ");
			}
			num--;
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void reverseMirrorPyramidcharRowConst(int row)
	{
		int space=0;
		int star=row*2-1;
		char ch=(char)('a'+row-1);
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(ch+" ");
			}
			ch--;
			space+=1;
			star-=2;
			System.out.println();
		}
	}

	public static void charactersStsrtsFrom_a(int row)
	{
		int space=0;
		int star=row*2-1;
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(ch+++" ");
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void rowConstNumbers(int row)
	{
		int space=0;
		int star=row*2-1;
		for(int i=1;i<=row;i++)
		{
			int num=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(num+++" ");
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	
	public static void _1_0_1_count(int row)
	{
		int space=0;
		int star=row*2-1;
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
					System.out.print("0"+" ");
				}
				else
				{
					System.out.print("1"+" ");
				}
				count++;
				
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void _1_0_1_count_outside(int row)
	{
		int space=0;
		int star=row*2-1;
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
					System.out.print("1"+" ");
				}
				else
				{
					System.out.print("0"+" ");
				}
				count++;
				
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void _A_1_A_count(int row)
	{
		int space=0;
		int star=row*2-1;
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
					System.out.print("1"+" ");
				}
				else
				{
					System.out.print("A"+" ");
				}
				count++;
				
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void _A_1_A_countOutSide(int row)
	{
		int space=0;
		int star=row*2-1;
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
					System.out.print("1"+" ");
				}
				else
				{
					System.out.print("A"+" ");
				}
				count++;
				
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void reverseMirrorPyramidPalindromeNumbers(int row)
	{
		int space=0;
		int star=row*2-1;
		for(int i=1;i<=row;i++)
		{
			int num=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(num++ +" ");
				}
				else
				{
					System.out.print(num-- +" ");
				}
				
			}
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	public static void reverseMirrorPyramidPalindromeNumberReverseOrder(int row)
	{
		int space=0;
		int star=row*2-1;
		int num=row;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(num-- +" ");
				}
				else
				{
					System.out.print(num++ +" ");
				}
				
			}
			num=row-i;
			space+=1;
			star-=2;
			System.out.println();
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		printPalindromicMirrorPyramid(row);
		System.out.println("---------------------------");
		reverseMirrorPyramid(row);
		System.out.println("---------------------------");
		reverseMirrorPyramidRowConst(row);
		System.out.println("---------------------------");
		reverseMirrorPyramidcharRowConst(row);
		System.out.println("---------------------------");
		rowConstNumbers(row);
		System.out.println("----------------------------");
		charactersStsrtsFrom_a(row);
		System.out.println("---------------------------");
		_1_0_1_count(row);
		System.out.println("---------------------------");
		_1_0_1_count_outside(row);
		System.out.println("----------------------------");
		_A_1_A_count(row);
		System.out.println("-----------------------------");
		_A_1_A_countOutSide(row);
		System.out.println("----------------------------");
		reverseMirrorPyramidPalindromeNumbers(row);
		System.out.println("-----------------------------");
		reverseMirrorPyramidPalindromeNumberReverseOrder(row);

	}
}
