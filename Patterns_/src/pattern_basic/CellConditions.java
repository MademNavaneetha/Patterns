package pattern_basic;

import java.util.Scanner;

public class CellConditions
{
   public static void cellConditionRemove1Starlft_top(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==1 && j!=1||j==1 && i!=1)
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
   public static void cellConditionRemove2StarRight_Bottom(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==row && j!=col||j==col && i!=row)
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
   public static void cellConditionRemove3StarLeft_Bottom(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(j==1 && i!=row||i==row&&j!=1)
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
   public static void cellConditionRemove4StarRight_Bottom(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(j==col && i!=row||i==row&& j!=col)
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
   public static void removeEachCornerStars(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
               if(i==1 && j!=1&& j!=col||
                  j==1 && i!=1 && i!=row||
                  i==row&&j!=1&&j!=col||
                  j==col && i!=row && i!=1)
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
   public static void patternA(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==1&& j!=1&&j!=col ||
					   j==1 && i!=1||
					   j==col&& i!=1||
					   i==row/2+1)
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
   public static void patternB(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if((i==row/2+1)||
					 i==1 && j!=col|| j==1  || i==row &&j!=col|| j==col&& i!=1 && i!=row)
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
   public static void patternC(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==1 && j!=1|| j==1 && i!=row && i!=1 || i==row && j!=1 )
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
   public static void patternD(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==1 && j!=col|| j==1 || i==row && j!=col  || j==col && i!=row && i!=1)
				   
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
   public static void patternE(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==1 || j==1 || i==row  || i==row/2+1 )
				   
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
   public static void patternF(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if(i==1 || j==1 || i==row/2+1 )
				   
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
   public static void patternH(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( j==1||j==col || i==row/2+1 )
				   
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
   public static void patternI(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( i==1||i==row || j==col/2+1 )
				   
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
   public static void patternL(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( j==1||i==row  )
				   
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
   public static void patternN(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( j==1||j==col||i==j )
				   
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
   public static void patternT(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( i==1||j==col/2+1 )
				   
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
   
   public static void patternU(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( j==1&& i!=row||j==col && i!=row||i==row && j!=1 && j!=col)
				   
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
   public static void patternZ(int row,int col)
   {
	   for(int i=1;i<=row;i++)
	   {
		   for(int j=1;j<=col;j++)
		   {
			   if( i==1 || i==row || i+j==row+1)
				   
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
   
   
   
   public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter row ");
	int row=sc.nextInt();
	System.out.println("Enter col");
	int col=sc.nextInt();
	cellConditionRemove1Starlft_top(row,col);
	System.out.println("-----------------------------------");
	cellConditionRemove2StarRight_Bottom(row,col);
	System.out.println("-----------------------------------");
	cellConditionRemove3StarLeft_Bottom(row,col);
	System.out.println("-----------------------------------");
	cellConditionRemove4StarRight_Bottom(row,col);
	System.out.println("-----------------------------------");
	removeEachCornerStars(row,col);
	System.out.println("-------------------------------------");
	patternA(row,col);
	System.out.println("-------------------------------------");
	patternB(row,col);
	System.out.println("-------------------------------------");
	patternC(row,col);
	System.out.println("-------------------------------------");
	patternD(row,col);
	System.out.println("-------------------------------------");
	patternE(row,col);
	System.out.println("-------------------------------------");
	patternF(row,col);
	System.out.println("-------------------------------------");
	patternH(row,col);
	System.out.println("-------------------------------------");
	patternI(row,col);
	System.out.println("-------------------------------------");
	patternL(row,col);
	System.out.println("-------------------------------------");
	patternN(row,col);
	System.out.println("-------------------------------------");
	patternT(row,col);
	System.out.println("-------------------------------------");
	patternU(row,col);
	System.out.println("-------------------------------------");
	patternZ(row,col);
 }
}
