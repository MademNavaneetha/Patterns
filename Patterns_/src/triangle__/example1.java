package triangle__;

import java.util.Scanner;

public class example1 
{
	public static void print(int row)
	{
		int count=0;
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
				System.out.println();
			}
		}
	}
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		
	}
}
