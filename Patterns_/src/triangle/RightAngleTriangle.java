package triangle;

import java.util.Scanner;

public class RightAngleTriangle
{
 public static void rightAngled(int row,int col)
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
 public static void rightAngledWithNum(int row,int col)
 {
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(j+" ");
		 }
		 System.out.println();
	 }
	
 }
 public static void rightAngledAlphabat(int row,int col)
 {
	 for(int i=1;i<=row;i++)
	 {
		 char ch='a';
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(ch++ +" ");
		 }
		 System.out.println();
	 }
	
 }
 public static void rightAngledTriangleFloydsNums(int row,int col)
 {
	 int num=1;
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(num++ +" ");
		 }
		 System.out.println();
	 }
	
 }
 public static void rightAngledTriangleFloydsChar(int row,int col)
 {
	 char ch='a';
	 for(int i=1;i<=row;i++)
	 {
		 for(int j=1;j<=i;j++)
		 {
			 System.out.print(ch++ +" ");
		 }
		 System.out.println();
	 }
	
 }
 public static void chessBoard(int row,int col)
	{
		 int count=0;
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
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
			 System.out.println();
		
		 }
	}
 public static void alternativeTriangle_A_1_(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 if(j%2==1)
				 {
					 System.out.print("A"+" ");
				 }
				 else
				 {
					 System.out.print("1"+" ");
				 } 

			
			 }
			 System.out.println();
		
		 }
	}
 public static void alternativeTriangle_1_0_(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=i;j++)
			 {
				 if(j%2==1)
				 {
					 System.out.print("1"+" ");
				 }
				 else
				 {
					 System.out.print("0"+" ");
				 } 

			
			 }
			 System.out.println();
		
		 }
	}
 public static void alternativeTriangle_A_1_count(int row,int col)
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
 public static void alternativeTriangle_alpha_num(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 int num=1;
			 char ch='a';
			 for(int j=1;j<=i;j++)
			 {
				 if(i%2==1)
				 {
					 System.out.print(num++ +" ");
				 }
				 else
				 {
					 System.out.print(ch+++" ");
				 } 
				 
			 }
			
			 System.out.println();
		
		 }
	}
 public static void alternativeTriangleMirrorAngle(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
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
 public static void rightAngleMirror_Num(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 int num=1;
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1 )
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
 public static void rightAngleMirror_Alphabets(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			char ch='a';
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1 )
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
 public static void rightAngleMirror_Num_col(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1 )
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
 public static void rightAngleMirror_Num_Alpha_from_last(int row,int col)
	{
		 for(int i=1;i<=row;i++)
		 {
			 char ch=(char)('a'+row-i);
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1 )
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
 public static void rightAngleMirror_1_0(int row,int col)
	{
	 int count=0;
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1)
				 {
					 if(count%2==0)
					 {
						 System.out.print("1"+" ");
					 }
					 else {
						 System.out.print("0"+" ");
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
 public static void rightAngleMirror_0_1(int row,int col)
	{
	 int count=1;
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1)
				 {
					 if(count%2==0)
					 {
						 System.out.print("0"+" ");
					 }
					 else {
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
 public static void rightAngleMirror_A_1(int row,int col)
	{
	 int count=1;
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1)
				 {
					 if(count%2==0)
					 {
						 System.out.print("1"+" ");
					 }
					 else {
						 System.out.print("A"+" ");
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

 public static void rightAngleMirror_1_A(int row,int col)
	{
	 int count=1;
		 for(int i=1;i<=row;i++)
		 {
			 for(int j=1;j<=col;j++)
			 {
				 if(i+j>=row+1)
				 {
					 if(count%2==0)
					 {
						 System.out.print("1"+" ");
					 }
					 else {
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
	System.out.println("Enter column");
	int col=sc.nextInt();
	rightAngled(row,col);
	System.out.println("------------------------------");
	rightAngledWithNum(row,col);
	System.out.println("------------------------------");
	rightAngledAlphabat(row,col);
	System.out.println("------------------------------");
	rightAngledTriangleFloydsNums(row,col);
	System.out.println("------------------------------");
	rightAngledTriangleFloydsChar(row,col);
	System.out.println("------------------------------");
	chessBoard(row,col);
	System.out.println("------------------------------");
	alternativeTriangle_A_1_(row,col);
	System.out.println("-------------------------------");
	alternativeTriangle_1_0_(row,col);
	System.out.println("-------------------------------");
	alternativeTriangle_A_1_count(row,col);
	System.out.println("--------------------------------");
	alternativeTriangle_alpha_num(row,col);
	System.out.println("--------------------------------");
	alternativeTriangleMirrorAngle(row,col);
	System.out.println("--------------------------------");
	rightAngleMirror_Num(row,col);
	System.out.println("---------------------------------");
	rightAngleMirror_Alphabets(row,col);
	System.out.println("----------------------------------");
	rightAngleMirror_Num_col(row,col);
	System.out.println("---------------------------------");
	rightAngleMirror_Num_Alpha_from_last(row,col);
	System.out.println("--------------------------------");
	rightAngleMirror_1_0(row,col);
	System.out.println("---------------------------------");
	rightAngleMirror_0_1(row,col);
	System.out.println("---------------------------------");
	rightAngleMirror_A_1(row,col);
	System.out.println("-------------------------");
	rightAngleMirror_1_A(row,col);
	
  }
}

