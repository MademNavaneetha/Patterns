package pattern_basic;

import java.util.Scanner;

public class Alphabets_2
{
	 public static void patternG(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(i==1 &&j!=1 ||
						   j==1 && i!=1 && i!=row ||
						   i==row && j!=col &&j!=1|| 
						   j==col&& i>=row/2+1 && i!=row || 
						   i==row/2+1 && j>=col/2+1 )
					   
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
	 public static void patternJ(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(i==1||j==col/2+1 && i!=row||j==1 && i>=col/2+1 && i!=row ||i==row && j!=1 && j<=row/2+1 && j!=col/2+1) 
					   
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
	 public static void patternM(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(j==1||j==col || i==j && j<=col/2+1 ||i+j==row+1 && j>=col/2+1) 
					   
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
	 public static void patternP(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(j==1||i==1 && j!=col ||j==col && i <row/2+1 && i!=1||i==row/2+1 && j!=col ) 
					   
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
	 public static void patternR(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(i==1 && j!=1 ||j==2||j==col && i<=row/2+1||i==j && j>=col/2+1|| i==row/2+1 && j!=1) 
					   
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
	 public static void patternS(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(i==1 ||i==row||j==1 && i<=row/2+1||j==col && i>=row/2+1||i==row/2+1) 
					   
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
	 public static void patternW(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(j==1||j==col||i==j && j>=col/2+1||i+j==row+1 && j<=col/2+1) 
					   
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
	 public static void patternQ(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(i==1 && j!=1 && j!=col||
						   j==1 && i!=row-1 && i!=1&& i!=row||
						   j==col && i!=row-1 && i!=1||
						   i==j && j>=col/2+1 || i==row-1 && j!=1 &&  j!=col ) 
					   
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
	 public static void patternK(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(j==col/2||i==j && j>=col/2+1|| i+j==row+1 && j>=col/2+1) 
					   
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
	 public static void patternY(int row,int col)
	   {
		   for(int i=1;i<=row;i++)
		   {
			   for(int j=1;j<=col;j++)
			   {
				   if(i==j && j<=col/2+1||i+j==row+1 && j>=col/2+1||j==col/2+1 && i>=row/2+1) 
					   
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
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Enter row");
    	int row=sc.nextInt();
    	System.out.println("Enter row");
    	int col=sc.nextInt();
    	patternG(row,col);
    	System.out.println("-----------------------------");
    	patternJ(row,col);
    	System.out.println("-----------------------------");
    	patternM(row,col);
    	System.out.println("-----------------------------");
    	patternP(row,col);
    	System.out.println("-----------------------------");
    	patternR(row,col);
    	System.out.println("-----------------------------");
    	patternS(row,col);
    	System.out.println("-----------------------------");
    	patternW(row,col);
    	System.out.println("-----------------------------");
    	patternQ(row,col);
    	System.out.println("-----------------------------");
    	patternK(row,col);
    	System.out.println("-----------------------------");
    	patternY(row,col);
	}
}
