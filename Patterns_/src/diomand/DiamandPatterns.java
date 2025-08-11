package diomand;

import java.util.Scanner;

public class DiamandPatterns
{
	public static void printStarPattern(int row)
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
				for(int k=1;k<=star;k++)
				{
					System.out.print("*"+" ");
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
	public static void diomand_1_n(int row)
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
				
					System.out.print(num++ +" ");
			
			}
			if(i<=row/2)
			{
				space-=1;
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
	
	public static void diomand_a_to_z(int row)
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
				
					System.out.print(ch++ +" ");
				
			}
			if(i<=row/2)
			{
				space-=1;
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
	public static void diomand_a_and_1(int row)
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
			int num=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				   if(i%2==0)
				   {
					   System.out.print(num++ +" ");
				   }
				   else
				   {
					   System.out.print(ch++ +" ");
				   }
					
				
			}
			if(i<=row/2)
			{
				space-=1;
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
	public static void diomand_0_1_internalCount(int row)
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
			int num=1;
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
			if(i<=row/2)
			{
				space-=1;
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
	public static void diomand_0_1_outsideCount(int row)
	{
		int space=row-1;
		int star=1;
		int count=1;
		if(row%2==0)
		{
			row=row+1;
		}
		for(int i=1;i<=row;i++)
		{
			char ch='a';
			int num=1;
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
			if(i<=row/2)
			{
				space-=1;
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
	public static void diomand_A_1_internalCount(int row)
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
			int count=1;
			for(int j=1;j<=space;j++)
			{
				System.out.print(" "+" ");
			}
			for(int k=1;k<=star;k++)
			{
				   if(count%2==0)
				   {
					   System.out.print("1" +" ");
				   }
				   else
				   {
					   System.out.print("A" +" ");
				   }
					
				count++;
			}
			if(i<=row/2)
			{
				space-=1;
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
	public static void diomand_A_1_outsideCount(int row)
	{
		int space=row-1;
		int star=1;
		int count=1;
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
			for(int k=1;k<=star;k++)
			{
				   if(count%2==0)
				   {
					   System.out.print("1" +" ");
				   }
				   else
				   {
					   System.out.print("A" +" ");
				   }
					
				count++;
			}
			if(i<=row/2)
			{
				space-=1;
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
	public static void diomand_1_to_palindromeseries(int row)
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
				space-=1;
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
	public static void diomand_a_to_palindromeseries(int row)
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
				space-=1;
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
	public static void diomand_1_to_Reverse_palindromeseries(int row)
	{
		
		int space=row-1;
		int star=1;
		int m=1;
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
			int n=m;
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
				space-=1;
				star+=2;
			   m++;
			}
			else
			{
				space+=1;
				star-=2;
				m--;
			
			}

			System.out.println();
		}
	}
	public static void diomand_a_to_Reverse_palindromeseries(int row)
	{
		int space=row-1;
		int star=1;
		int m=1;
        char ch='a';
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
			char ch1=ch;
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
				space-=1;
				star+=2;
			    ch++;
			}
			else
			{
				space+=1;
				star-=2;
				ch--;
			
			}

			System.out.println();
		}
	}
   public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter row ");
	int row=sc.nextInt();
	printStarPattern(row);
	diomand_1_n(row);
	diomand_a_to_z(row);
	diomand_a_and_1(row);
	diomand_0_1_internalCount(row);
	diomand_0_1_outsideCount(row);
	diomand_A_1_internalCount(row);
	diomand_A_1_outsideCount(row);
	diomand_1_to_palindromeseries(row);
	diomand_a_to_palindromeseries(row);
	diomand_1_to_Reverse_palindromeseries(row);
	diomand_a_to_Reverse_palindromeseries(row);
}
   
}
