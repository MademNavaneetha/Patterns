package pattern_basic;

import java.util.Scanner;

public class Suare {
	public static void printPatternStar(int row,int col)
	{
		for(int i=1;i<=row;i++)
	    {
	    	for(int j=1;j<=col;j++)
	    	{
	    		System.out.print("*"+ " ");
	    	}
	    	System.out.println();
	    }
	}
	public static void printPatternNum(int row,int col)
	{
		for(int i=1;i<=row;i++)
	    {
	    	for(int j=1;j<=col;j++)
	    	{
	    		System.out.print("1"+ " ");
	    	}
	    	System.out.println();
	    }
	}
	public static void printPatternAlphabet(int row,int col)
	{
		for(int i=1;i<=row;i++)
	    {
	    	for(int j=1;j<=col;j++)
	    	{
	    		System.out.print("a"+ " ");
	    	}
	    	System.out.println();
	    }
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no of rows ");
		int row=sc.nextInt();
	    System.out.println("Enter no of colomns ");
	    int col=sc.nextInt();
	    printPatternStar(row,col);
	    printPatternNum(row,col);
	    printPatternAlphabet(row,col);
	}

}
