package triangle;

import java.util.Scanner;

public class Phase1
{
 public static void rightAngledTriangle_stars(int row)
 {
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print("*"+" ");
		 }
		 System.out.println();
	 }
 }
 public static void rightAngledTriangle_Numbers(int row)
 {
	for(int i=1;i<=row;i++)
	{
		 int num=1;
		for(int j=1;j<=i;j++)
		{
			System.out.print(num+++" ");
		}
		System.out.println();
	}
 }
 public static void rightAngledTriangle_Alphabets(int row)
 {
	 for(int i=1;i<=row;i++)
	 {
		 char ch='a';
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(ch+++" ");
		 }
		 System.out.println();
	 }
 }
 public static void rightAngledTriangleFloydsNums(int row)
 {
	 int num=1;
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(num+++" ");
		 }
		 System.out.println();
	 }
 }
 public static void rightAngledTriangleFloydsChars(int row)
 {
	 char ch='a';
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(ch+++" ");
		 }
		 System.out.println();
	 }
 }
 public static void rightAngledTriangle_A_1_count(int row)
 {
	 int count=1;
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 if(count%2==1)
			 {
				 System.out.print("A"+" ");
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
 public static void rightAngledTriangle_A_1(int row)
 {
	for(int i=1;i<=row;i++)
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
  public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter row ");
     int row=sc.nextInt();
     rightAngledTriangle_stars(row);
     rightAngledTriangle_Numbers(row);
     rightAngledTriangle_Alphabets(row);
     rightAngledTriangleFloydsNums(row);
     rightAngledTriangleFloydsChars(row);
     rightAngledTriangle_A_1_count(row);
     rightAngledTriangle_A_1(row);

}
}
