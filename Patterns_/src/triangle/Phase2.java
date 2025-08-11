package triangle;

import java.util.Scanner;

public class Phase2 
{
	public static void mirrorRightAngleTriangle(int row)
	{
		 for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=row;j++)
			   {
				   if(i+j>=row+1)
				   {
					   System.out.print("*"+" ");
				   }
				   else
				   {
					   System.out.print(" "+" ");
				   }
			   }
			   System.out.println();
		   }
	}
	public static void mirrorRightAngleTriangleNums(int row)
	{
		for(int i=1;i<=row;i++)
		{
			int num=1;
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
				{
					System.out.print(num++ +" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			}
			System.out.println();
		}
	}
	public static void mirrorRightAngleTriangleChars(int row)
	{
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
				{
					System.out.print(ch+++" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			}
			System.out.println();
		}
	}
	public static void mirrorRightAngleTriangle_1_rows(int row)
	{
		for(int i=1;i<=row;i++)
		{
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
				{
					System.out.print(j +" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			}
			System.out.println();
		}
	}
	public static void mirrorRightAngleTriangle_char_basedOn_Rows(int row)
	{

		for(int i=1;i<=row;i++)
		{
			char ch=(char)('a'+row-i);
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
				{
					System.out.print(ch++ +" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
				
			}
			System.out.println();
		}
	}
	public static void mirrorRightAngleTriangle_1_0(int row)
	{

		int count=1;
		for(int i=1;i<=row;i++)
		{
		
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
				{
					if(count%2==0)
					{
						System.out.print("0"+" ");
					}
					else
					{
						System.out.print("1"+" ");
					}
				}
				else
				{
					System.out.print(" "+" ");
				}
				count++;
			}
			
			System.out.println();
		}
	}
	public static void mirrorRightAngleTriangle_1_0_1(int row)
	{

		int count=1;
		for(int i=1;i<=row;i++)
		{
		
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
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
				
				else
				{
					System.out.print(" "+" ");
				}
				
			}
			
			System.out.println();
		}
	}
	public static void mirrorRightAngleTriangle_A_1(int row)
	{

		int count=1;
		for(int i=1;i<=row;i++)
		{
		
			for(int j=1;j<=row;j++)
			{
				if(i+j>=row+1)
				{
					if(count%2==0)
					{
						System.out.print("A"+" ");
					}
					else
					{
						System.out.print("1"+" ");
					}
				}
			  else
				{
					System.out.print(" "+" ");
				}
				count++;
			}
		
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		mirrorRightAngleTriangle(row);
		mirrorRightAngleTriangleNums(row);
		mirrorRightAngleTriangleChars(row);
		mirrorRightAngleTriangle_1_rows(row);
		mirrorRightAngleTriangle_char_basedOn_Rows(row);
		mirrorRightAngleTriangle_1_0(row);
		mirrorRightAngleTriangle_1_0_1(row);
		mirrorRightAngleTriangle_A_1(row);
	}
}
