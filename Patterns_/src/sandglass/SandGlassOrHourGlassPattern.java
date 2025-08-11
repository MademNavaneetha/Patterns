package sandglass;

import java.util.Scanner;

public class SandGlassOrHourGlassPattern 
{  

	public static void star(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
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
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void NumRowConst(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
		int m=1;
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			int n=m;
			for(int k=1;k<=star;k++)
			{
				System.out.print(n+" ");
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
				m++;
			}
			else
			{
				space-=1;
				star+=2;
				m--;
			}
			System.out.println();
		}
	}
	public static void CharRowConst(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
		char ch='a';
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			char ch1=ch;
			for(int k=1;k<=star;k++)
			{
				System.out.print(ch +" ");
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
				ch++;
			}
			else
			{
				space-=1;
				star+=2;
				ch--;
			}
			System.out.println();
		}
	}
	public static void Num1_nRowConst(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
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
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void CharRowConst_a_to_z(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			char ch1=ch;
			for(int k=1;k<=star;k++)
			{
				System.out.print(ch++ +" ");
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void print_0_1(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
        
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
					System.out.print( "0"+" ");
				}
				else
				{
					System.out.print("1"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void print_0_1_outside_count(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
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
					System.out.print( "0"+" ");
				}
				else
				{
					System.out.print("1"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void print_1_A_inside_count(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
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
					System.out.print( "1"+" ");
				}
				else
				{
					System.out.print("A"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void print_1_A_outside_count(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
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
					System.out.print( "1"+" ");
				}
				else
				{
					System.out.print("A"+" ");
				}
				count++;
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void printPalindromic(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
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
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void printPalindromicAlpha(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
		for(int i=1;i<=row;i++)
		{
		   char ch='a';
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				if(k<=star/2)
				{
					System.out.print(ch++ +" ");
				}
				else
				{
					System.out.print(ch-- +" ");
				}
			}
			if(i<=row/2)
			{
				space+=1;
				star-=2;
			}
			else
			{
				space-=1;
				star+=2;
			}
			System.out.println();
		}
	}
	public static void printPalindromicReverse(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
		int m=row/2+1;
		for(int i=1;i<=row;i++)
		{
		  int num=m;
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
			if(i<=row/2)
			{
				space+=1;
				star-=2;
				m--;
			}
			else
			{
				space-=1;
				star+=2;
				m++;
			}
			System.out.println();
		}
	}
	public static void printReversePalindromicAlpha(int row)
	{
		if(row%2==0)
		{
			row=row+1;
		}
		int space=0;
		int star=row;
		char ch=(char)('a'+row/2);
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
				space+=1;
				star-=2;
				ch--;
			}
			else
			{
				space-=1;
				star+=2;
				ch++;
			}
			System.out.println();
		}
	}
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter row ");
	int row=sc.nextInt();
	star(row);
	System.out.println("-------------");
	NumRowConst(row);
	System.out.println("--------------");
	CharRowConst(row);
	System.out.println("--------------");
	Num1_nRowConst(row);
	System.out.println("--------------");
	CharRowConst_a_to_z(row);
	System.out.println("---------------");
	print_0_1(row);
	System.out.println("--------------");
	print_1_A_inside_count(row);
	System.out.println("--------------");
	print_0_1_outside_count(row);
	System.out.println("-------------");
	print_1_A_outside_count(row);
	System.out.println("------------");
	printPalindromic(row);
	System.out.println("--------------");
	printPalindromicReverse(row);
	System.out.println("------------------");
	printPalindromicAlpha(row);
	System.out.println("----------------");
	printReversePalindromicAlpha(row);
  }
}
