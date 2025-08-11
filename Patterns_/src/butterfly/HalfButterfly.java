package butterfly;

import java.util.Scanner;

public class HalfButterfly
{
    public static void printStars(int row)
    {
    	if(row%2==0)
    	{
    		row=row+1;
    	}
    	int space=(row*2)-2;
    	int star=1;
    	for(int i=1;i<=row;i++)
    	{
    	    for(int j=1;j<=star;j++)
    	    {
    	    	System.out.print("*"+" ");
    	    }
    	    for(int k=1;k<=space;k++)
    	    {
    	    	System.out.print(" "+" ");
    	    }
    	    for(int l=1;l<=star;l++)
    	    {
    	    	System.out.print("*"+" ");
    	    }
    	    space-=2;
    	    star+=1;
    	    System.out.println();
    	}
    }
    public static void printStarsButtely(int row)
    {
    	if(row%2==0)
    	{
    		row=row+1;
    	}
    	int space=0;
    	int star=row;
    	for(int i=1;i<=row;i++)
    	{
    	    for(int j=1;j<=star;j++)
    	    {
    	    	System.out.print("*"+" ");
    	    }
    	    for(int k=1;k<=space;k++)
    	    {
    	    	System.out.print(" "+" ");
    	    }
    	    for(int l=1;l<=star;l++)
    	    {
    	    	System.out.print("*"+" ");
    	    }
    	    space+=2;
    	    star-=1;
    	  
    	    System.out.println();
    	}
    	
    }
    public static void butterfly_stars(int row)
    {
    	if(row%2==0)
    	{
    		row=row+1;
    	}
    	int space=row-1;
    	int star=1;
    	for(int i=1;i<=row;i++)
    	{
    		for(int j=1;j<=star;j++)
    		{
    			System.out.print("*"+" ");
    		}
    		for(int k=1;k<=space;k++)
    		{
    			System.out.print(" "+" ");
    		}
    		for(int l=1;l<=star;l++)
    		{
    			System.out.print("*"+" ");
    		}
    		if(i<=row/2)
    		{
    			space=space-2;
    			star=star+1;
    	    }
    		else
    		{
    			space=space+2;
    			star=star-1;
    		}
    		System.out.println();
    	}
    }
    public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row");
		int row=sc.nextInt();
		printStars(row);
		System.out.println("--------------------------------");
		printStarsButtely(row);
		System.out.println("---------------------------------");
		butterfly_stars(row);
		System.out.println("-------------");
	}
}
