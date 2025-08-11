package Pyramid;

import java.util.Scanner;

public class PalindromicNumberPyramid 
{
	public static void pyramid(int row)
	{
		int space=row-1;
		int star=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			int n=1;
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(n++ +" ");
				}
				else
				{
					System.out.print(n--+" ");
				}
			}
		     space--;
		     star=star+2;	
			 System.out.println();
			
		}
		
	}
	public static void pyramidPalindromeAlphabets(int row)
	{
		int space=row-1;
		int star=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			char ch='a';
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(ch++ +" ");
				}
				else
				{
					System.out.print(ch--+" ");
				}
			}
		     space--;
		     star=star+2;	
			 System.out.println();
		}
	}
	
	public static void pyramidPalindrome_Alpha_Num(int row)
	{
		int space=row-1;
		int star=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			char ch='a';
			int num=1;
			for(int k=1;k<=star;k++)
			{
				if(i%2==0)
				{
					if(k<=star/2)
					{
						System.out.print(ch++ +" ");
					}
					else
					{
						System.out.print(ch--+" ");
					}
				}
				else
				{
					if(k<=star/2)
					{
						System.out.print(num++ +" ");
					}
					else
					{
						System.out.print(num--+" ");
					}
				}
			
			}
		     space--;
		     star=star+2;	
			 System.out.println();
		}
	}
	public static void pyramidPalindromeAlphabetsReverse(int row)
	{
		int space=row-1;
		int star=1;
	
		for(int i=1;i<=row;i++)
		{
			char ch=(char)('a'+i-1);
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(ch-- +" ");
				}
				else
				{
					System.out.print(ch++ +" ");
				}
			}
			
		     space--;
		     star=star+2;	
			 System.out.println();
		}
	}
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		pyramid(row);
		pyramidPalindromeAlphabets(row);
		pyramidPalindrome_Alpha_Num(row);
		pyramidPalindromeAlphabetsReverse(row);
	}
}
