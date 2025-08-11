package hallopatterns;

import java.util.Scanner;

public class HalloDiamands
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
				if(j==1|| j==star)
				{
					System.out.print("*"+" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			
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
	   public static void main(String[] args) {
		   Scanner sc=new Scanner(System.in);
		   System.out.println("Enter row");
		   int row=sc.nextInt();
		   printStars(row);
	   }
}
