package pattern_basic;

import java.util.Scanner;

public class CombinationChar {
       public static void printCharRowConst(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i%2==0)
    			   {
    				   System.out.print("@"+" ");
    			   }
    			   else
    			   {
    				   System.out.print("*"+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void printCharColConst(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(j%2==0)
    			   {
    				   System.out.print("@"+" ");
    			   }
    			   else
    			   {
    				   System.out.print("*"+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void  printNumComRowConst(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   char ch='a';
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i%2==1)
    			   {
    				   System.out.print(j+" ");
    			   }
    			   else
    			   {
    				   System.out.print(ch++ +" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void printNumCharColConst(int row,int col)
       {
    	   int num=1;
    	   char ch='a';
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(j%2==0)
    			   {
    				   System.out.print(ch++ +" ");
    			   }
    			   else
    			   {
    				   System.out.print(num++ +" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void print0_and_1RowConst(int row ,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i%2==1)
    			   {
    				   System.out.print(1+" ");
    			   }
    			   else
    			   {
    				   System.out.print(0+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void print0_and_1ColConst(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(j%2==1)
    			   {
    				   System.out.print(1+" ");
    			   }
    		
    			                                  else
    			   {
    				   System.out.print(0+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void print_A_and_1_RowConst(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i%2==1)
    			   {
    				   System.out.print('A'+" ");
       }
    			   else
    			   {
    				   System.out.print(1+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
    	
       }
       public static void print_A_and_1_ColConst(int row,int col)
       {
  
    	   for(int i=1;i<=row;i++)
    	   {
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(j%2==1)
    			   {
    				   System.out.print('A'+" ");
    			   }
    			   else
    			   {
    				   System.out.print(1+" ");
    			   }
    		   }
    		   System.out.println();
    	   }
    	
       }
       public static void printDynamicArray_num_and_char_RowConst(int row,int col)
       {
    	  
    	   for(int i=1;i<=row;i++)
    	   {
    		   char ch=(char)('a'+row-1);
    		   int n=row;
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i%2==1)
    			   {
    				   System.out.print(n--+" ");
    			   }
    			   else
    			   {
    				   System.out.print(ch-- +" ");
    			   }
    		   }
    		   System.out.println();
    	   }
       }
       public static void printEvenOddRowConst(int row,int col)
       {
    	   for(int i=1;i<=row;i++)
    	   {
    		   int even=2;
    		   int odd=1;
    		   for(int j=1;j<=col;j++)
    		   {
    			   if(i%2==1)
    			   {
    				   System.out.print(even +" ");
    				   even=even+2;
    			   }
    			   else
    			   {
    				   System.out.print( odd+" ");
    				   odd=odd+2;
    			   }
    		   }
    		   System.out.println(); 
    	   }
       }
       
       public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter rows value ");
		int row=sc.nextInt();
		System.out.println("Enter col value");
		int col=sc.nextInt();
		printCharRowConst(row,col);
		System.out.println("  ---------------------------");
		printCharColConst(row,col);
		System.out.println("  ---------------------------");
		printNumComRowConst(row,col);
		System.out.println("  ---------------------------");
		printNumCharColConst(row,col);
		System.out.println("  ---------------------------");
		print0_and_1RowConst(row,col);
		System.out.println("  ---------------------------");
		print0_and_1ColConst(row,col);
		System.out.println("  ---------------------------");
		print_A_and_1_RowConst(row,col);
		System.out.println("  ---------------------------");
		print_A_and_1_ColConst(row,col);
		System.out.println("  ---------------------------");
		printDynamicArray_num_and_char_RowConst(row,col);
		System.out.println("  ---------------------------");
		printEvenOddRowConst(row,col);
		
	}
}
