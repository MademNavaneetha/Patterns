package diomand;

import java.util.Scanner;

public class Diamand
{
	public static void printStars(int row)
	{
		int space=row-1;
		int star =1;
		if(row%2==0)
		{
			row=row+1;
		}
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int j=1;j<=star;j++)
			{
				System.out.print("*"+" ");
			}
			if(i<=row/2)
			{
				space=space-1;
				star =star+2;
			}
			else
			{
				space=space+1;
				star =star-2;
			}
			System.out.println();
		}
	}
	public static void printNumbers(int row)
	{
		int space=row-1;
		int star=1;
		if(row%2==0)
		{
			row=row+1;
		}
		for(int i=1;i<=row;i++)
		{
			int num=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(num ++ +" ");
			}
			if(i<=row/2)
			{
				space--;
				star=star+2;
			}
			else
			{
				space++;
				star=star-2;
			}
			
			System.out.println();
		}
	}
	public static void printAlphabets(int row)
	{
		int space=row-1;
		int star=1;
		if(row%2==0)
		{
			row=row+1;
		}
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				System.out.print(ch ++ +" ");
			}
			if(i<=row/2)
			{
				space--;
				star=star+2;
			}
			else
			{
				space++;
				star=star-2;
			}
			
			System.out.println();
		}
	}
	public static void palindromeNumbesrs(int row)
	{
		int space=row-1;
		int star=1;
		int num=1;
		if(row%2==0)
		{
			row=row+1;
		}
		for(int i=1;i<=row;i++)
		{
		int n=num;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(n-- +" ");
				}
				else
				{
					System.out.print(n++ +" ");
				}
			}
			if(i<=row/2)
			{
				space--;
				star=star+2;
				num++;
			
			}
			else
			{
				space++;
				star=star-2;
		       num--;
			}
			
			System.out.println();
		}
	}
	public static void palindromeAlphabets(int row)
	{
		int space=row-1;
		int star=1;
		char ch='a';
		if(row%2==0)
		{
			row=row+1;
		}
		for(int i=1;i<=row;i++)
		{
		char ch1=ch;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(ch1-- +" ");
				}
				else
				{
					System.out.print(ch1++ +" ");
				}
			}
			if(i<=row/2)
			{
				space--;
				star=star+2;
				ch++;
			
			}
			else
			{
				space++;
				star=star-2;
		        ch--;
			}
			
			System.out.println();
		}
	}
	public static void print_0_1(int row)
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
					System.out.print("0"+" ");
				}
				else
				{
					System.out.print("1"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space--;
				star+=2;
			}
			else
			{
				space+=1;
				star-=2;
			}
			System.out.println();
		}
	}
	public static void print_1_0_1(int row)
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
					System.out.print("0"+" ");
				}
				else
				{
					System.out.print("1"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space--;
				star+=2;
			}
			else
			{
				space+=1;
				star-=2;
			}
			System.out.println();
		}
	}
	public static void print_A_1_(int row)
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
					System.out.print("A"+" ");
				}
				else
				{
					System.out.print("1"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space--;
				star+=2;
			}
			else
			{
				space+=1;
				star-=2;
			}
			System.out.println();
		}
	}
	public static void print_A_1(int row)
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
					System.out.print("1"+" ");
				}
				else
				{
					System.out.print("A"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space--;
				star+=2;
			}
			else
			{
				space+=1;
				star-=2;
			}
			System.out.println();
		}
	}
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   System.out.println("Enter row");
	   int row=sc.nextInt();
	   printStars(row);
	   printNumbers(row);
	   printAlphabets(row);
	   palindromeNumbesrs(row);
	   palindromeAlphabets(row);
	   print_0_1(row);
	   print_1_0_1(row);
	   print_A_1(row);
	   print_A_1_(row);
}
}
