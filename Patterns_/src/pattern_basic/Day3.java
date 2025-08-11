package pattern_basic;

import java.util.Scanner;

public class Day3 {
       public static void printOnlyOneRowOneColun(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==1 || j==1)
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
       public static void printOnlyOneRowOneColLast(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==row || j==col)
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
       public static void printOnlyOneRowOneColAllCorners(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==row || j==col|| i==1|| j==1)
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
       public static void printDiagonal(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==j)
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
       public static void printDiagonalRev(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i+j==row+1)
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
       public static void midCol(int row,int col)
       {
    	   if(col%2==0)
    	   {
    		   col++;
    	   }
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(j==(col/2)+1)
    			   {
    				   System.out.print("*"+" ");
    			   }
    			   else
    			   {
    					System.out.print("_"+" ");
    			   }
    		   }
    		   System.out.println();
    		   
    	   }
       }
       public static void midRow(int row,int col)
       {
    	   if(row%2==0)
    	   {
    		   row++;
    	   }
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==(row/2)+1)
    			   {
    				   System.out.print("*"+" ");
    			   }
    			   else
    			   {
    					System.out.print("_"+" ");
    			   }
    		   }
    		   System.out.println();
    		   
    	   }
       }
       public static void printDiagonalsCross(int row,int col)
       {
    	   if(row%2==0)
    	   {
    		   row++;
    	   }
    	   if(col%2==0)
    	   {
    		   col++;
    	   }
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==j || i+j==row+1)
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
       public static void printDiagonalsCrossWithNum(int row,int col)
       {
    	   if(row%2==0)
    	   {
    		   row++;
    	   }
    	   if(col%2==0)
    	   {
    		   col++;
    	   }
    	 
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==j || i+j==row+1)
    			   {
    				   System.out.print(i +" ");
    			   }
    			   else
    			   {
    				   System.out.print(" "+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void midRoCol(int row,int col)
       {
    	   if(row%2==0)
    	   {
    		   row++;
    	   }
    	   if(col%2==0)
    	   {
    		   col++;
    	   }
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==(row/2)+1|| j==col/2+1)
    			   {
    				   System.out.print("*"+" ");
    			   }
    			   else
    			   {
    					System.out.print("_"+" ");
    			   }
    		   }
    		   System.out.println();
    		   
    	   }
       }
       public static void zigZag(int row,int col)
       {
    	   if(row%2==0)
    	   {
    		   row++;
    	   }
    	   if(col%2==0)
    	   {
    		   col++;
    	   }
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==(row/2)+1|| j==col/2+1|| i==j|| i+j==row+1)
    			   {
    				   System.out.print("*"+" ");
    			   }
    			   else
    			   {
    					System.out.print("_"+" ");
    			   }
    		   }
    		   System.out.println();
    		   
    	   }
       }
       public static void printZ(int row,int col)
       {
    	   if(row%2==0)
    	   {
    		   row++;
    	   }
    	   if(col%2==0)
    	   {
    		   col++;
    	   }
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i==1|| i==row|| i+j==row+1)
    			   {
    				   System.out.print("*"+" ");
    			   }
    			   else
    			   {
    					System.out.print("_"+" ");
    			   }
    		   }
    		   System.out.println();
    		   
    	   }
       }
       
       public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row ");
		int row=sc.nextInt();
		System.out.println("Enter col");
		int col=sc.nextInt();
		System.out.println("---------------------------");
		printOnlyOneRowOneColun(row,col);
		System.out.println("---------------------------");
		printOnlyOneRowOneColLast(row,col);
		System.out.println("---------------------------");
		printOnlyOneRowOneColAllCorners(row,col);
		System.out.println("---------------------------");
		printDiagonal(row,col);
		System.out.println("---------------------------");
		printDiagonalRev(row,col);
		System.out.println("---------------------------");
		midCol(row,col);
		System.out.println("---------------------------");
		midRow(row,col);
		System.out.println("---------------------------");
		printDiagonalsCross(row,col);
		System.out.println("---------------------------");
		printDiagonalsCrossWithNum(row,col);
		System.out.println("---------------------------");
		midRoCol(row,col);
		System.out.println("---------------------------");
		zigZag(row,col);
		System.out.println("---------------------------");
		printZ(row,col);

		
		
	}
}
