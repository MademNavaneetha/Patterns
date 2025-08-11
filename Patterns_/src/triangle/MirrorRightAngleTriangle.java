package triangle;

import java.util.Scanner;

public class MirrorRightAngleTriangle
{
	public static void mirrorRightAngleTriangle(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 System.out.print("*"+" ");
				
			 }
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_Num(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 System.out.print(i+" ");
				
			 }
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_char(int row)
	 {
		char ch=(char )('a'+row-1);
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 System.out.print(ch+" ");
				
			 }
			 ch--;
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_char_Num(int row)
	 {
		char ch=(char )('a'+row-1);
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 if(i%2==0)
				 {
					 System.out.print(i+" ");
				 }
				 else
				 {
					 System.out.print(ch+" ");

				 }
			 }
			 ch--;
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_1_0(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 if(j%2==0)
				 {
					 System.out.print("0"+" ");
				 }
				 else
				 {
					 System.out.print("1"+" ");

				 }
			 }
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_1_0_count(int row)
	 {
		int count=1;
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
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
			
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_A_1(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 if(j%2==0)
				 {
					 System.out.print("1"+" ");
				 }
				 else
				 {
					 System.out.print("A"+" ");

				 }
			 }
			
			 System.out.println();
		 }
		
	 }
	public static void mirrorRightAngleTriangle_A_1_A(int row)
	 {
		int count=1;
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=i;j++)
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
			
			 System.out.println();
		 }
		
	 }
	public static void reverseMirrorRightAngleTriangle2_Print(int row)
	 {
		 for(int i=row;i>=1;i--)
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
	public static void reverseMirrorRightAngleTriangle2_num(int row)
	 {
		int num=1;
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=row;j++)
			 {
				if(i+j>=row+1)
				{
					System.out.print(num +" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			 }
			 num++;
			 System.out.println();
		 }
	 }
	public static void reverseMirrorRightAngleTriangle2_char(int row)
	 {
		char ch='a';
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=row;j++)
			 {
				if(i+j>=row+1)
				{
					System.out.print(ch +" ");
				}
				else
				{
					System.out.print(" "+" ");
				}
			 }
			 ch++;
			 System.out.println();
		 }
		
	 }
	public static void reverseMirrorRightAngleTriangle2_1_0_1(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 int count=1;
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
	public static void reverseMirrorRightAngleTriangle2_1_0_colConst(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 for(int j=1;j<=row;j++)
			 {
				if(i+j>=row+1)
				{ 
					if(j%2==0)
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
			 }
			 System.out.println();
		 }
		
	 }
	public static void reverseMirrorRightAngleTriangle2_A_1_count(int row)
	 {
		 for(int i=row;i>=1;i--)
		 {
			 int count=1;
			 for(int j=1;j<=row;j++)
			 {
				if(i+j>=row+1)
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
				else
				{
					System.out.print(" "+" ");
				}
			 }
			 System.out.println();
		 }
		
	 }
	 public static void main(String[] args)
	 {
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		mirrorRightAngleTriangle(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_Num(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_char(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_char_Num(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_1_0(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_1_0(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_A_1(row);
		System.out.println("---------------------------");
		mirrorRightAngleTriangle_A_1_A(row);
		System.out.println("------------------------");
		reverseMirrorRightAngleTriangle2_Print(row);
		System.out.println("------------------------");
		reverseMirrorRightAngleTriangle2_num(row);
		System.out.println("------------------------");
		reverseMirrorRightAngleTriangle2_char(row);
		System.out.println("------------------------");
		reverseMirrorRightAngleTriangle2_1_0_1(row);
		System.out.println("------------------------");
		reverseMirrorRightAngleTriangle2_1_0_colConst(row);
		System.out.println("------------------------");
		reverseMirrorRightAngleTriangle2_A_1_count(row);
		System.out.println("------------------------");
	 }
}
