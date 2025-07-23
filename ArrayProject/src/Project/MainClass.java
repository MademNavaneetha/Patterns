package Project;

import java.util.Arrays;
import java.util.Scanner;

public class MainClass 
{
        public static void main(String[] args) {
			Scanner sc=new Scanner (System.in);
			System.out.println("Enter size of the array");
			int size=sc.nextInt();
			int[] arr=new int[size];
			for(int i=0;i<=arr.length-1;i++)
			{
				System.out.println("Enter the element of index "+i);
				arr[i]=sc.nextInt();
			}
			System.out.println("Original Array "+Arrays.toString(arr));
			boolean flag=true;
		
        while(flag)
        {
        	System.out.println("Enter choice ");
        	System.out.println("1.Sum or product of Array elements ");
        	System.out.println("2.Even or odd of Array elements ");
        	System.out.println("3.Removeduplicate or print duplicates or print unique ");
        	System.out.println("4.Nth smallest or nth largest  of Array elements ");
        	System.out.println("5.sorting ascending/descending  Array elements ");
        	System.out.println("6.Rotaion left/right of Array elements ");
        	System.out.println("7.freuency  of Array elements ");
        	System.out.println("8.Exit.............. ");
        	System.out.println("Enter your choice ");
        	int choice=sc.nextInt();
        	if(!(choice>=1 && choice<=8))
        	{
        		System.err.println("Invalid choice re enter ");
        	}
        	char ch=' ';
        	switch(choice)
        	{
        	case 1:System.out.println("press below ");
        	       System.out.println("a for sum");
        	       System.out.println("b for product");
        	       while(true)
        	       {
        	    	   ch=sc.next().charAt(0);
            	       if(ch=='a'||ch=='A')
            	       {
            	    	   System.out.println(" sum of  elements"+SumAndProduct.sumOfArrayElements(arr));
            	    	   break;
            	       }
            	       else if(ch=='b'||ch=='B')
            	       {
            	    	   System.out.println("Product of elements "+SumAndProduct.productOfArrayElements(arr));
            	    	   break;
            	       }
            	       else
            	       {
            	    	   System.err.println("Invalid character ");
            	    	   System.out.println("Re enter chacter ");
            	       }
        	       }
        	       break;
        	case 2:System.out.println("press below ");
     	           System.out.println("a for  even elements list");
     	           System.out.println("b for  odd elements list ");
     	           System.out.println("c for sum of even elements ");
     	           System.out.println("d for prod of even elements ");
     	           System.out.println("e for sum of odd elements ");
     	           System.out.println("f for prod of odd elements ");
     	           while(true)
     	           {
     	    	   ch=sc.next().charAt(0);
         	       if(ch=='a'||ch=='A')
         	       {
         	    	 System.out.println("Even Elements");
         	    	 EvenAndOdd.printEven(arr);
         	    	   break;
         	       }
         	       else if(ch=='b'||ch=='B')
         	       {
           	    	 System.out.println("odd Elements");
         	    	  EvenAndOdd.printOdd(arr);
         	    	   break;
         	       }
         	       else  if(ch=='c'||ch=='C')
        	       {
        	    	   System.out.println("sum of even elements "+EvenAndOdd.EvenSum(arr));
        	    	   break;
        	       }
        	       else if(ch=='d'||ch=='D')
        	       {
        	    	   System.out.println("product of even elements "+EvenAndOdd.EvenProd(arr));
        	    	   break;
        	       }
        	       else  if(ch=='e'||ch=='E')
       	          {
       	    	   System.out.println("sum of odd elements "+EvenAndOdd.oddSum(arr));
       	    	   break;
       	          }
       	         else if(ch=='f'||ch=='F')
       	          {
       	    	   System.out.println("product of odd elements "+EvenAndOdd.oddProd(arr));
       	    	   break;
       	          }
         	       else
         	       {
         	    	   System.err.println("Invalid choice re enter ");
         	       }
     	       }
     	       break;
        	case 3:System.out.println("press below ");
                 	System.out.println("a.for print repeated elements ");
                 	System.out.println("b.remove extra duplicates ");
                 	System.out.println("c.print unique");
                 	while(true)
                 	{
                 		ch=sc.next().charAt(0);
                 		if(ch=='a'||ch=='A')
                 		{
                 	     System.out.println(" Repeated elements ");
                 	     Duplicates.printDuplicates(arr);
                 	     break;
                 		}
                 		else if(ch=='b'||ch=='B')
                 		{
                 			 System.out.println("After removing duplicates");
                     	     Duplicates.removeDuplicatesPrint(arr);
                     	     break;
                 		}
                 		else if(ch=='c'||ch=='C')
                 		{
                 			 System.out.println("Unique elements ");
                     	     Duplicates.removeDuplicatesPrint(arr);
                     	     break;
                 		}
                 		else
                 		{
                 			System.err.println("Invalid choice re-enter ");
                 			
                 		}
                 	}
                 	break;
        	case 4:System.out.println("press below ");
        	        System.out.println("a for nth largest");
        	        System.out.println("b for nth smallest");
        	        ch=sc.next().charAt(0);
        	        while(true)
        	        {
        	    	   if(ch=='a'||ch=='b')
           	        {
           	        	System.out.println("Enter nth value to find nth largest");
           	        	int n=sc.nextInt();
           	        	System.out.print(n+"th largest :");
           	            NthLargest.nthLargest(arr, n);
           	            break;
           	        }
           	        else if(ch=='b'|| ch=='B')
           	        {
           	        	System.out.println("Enter nth value to find nth smallest");
           	        	int n=sc.nextInt();
           	         	System.out.print(n+"th smallest :");
           	        	NthSmallest.nthSmallest(arr, n);
           	            break;
           	        }
           	        else
           	        {
           	        	System.err.println("Invalid choice re-enter ");
           	        }
        	       }
        	        break;
        	case 5:
        		System.out.println("press below ");
    	        System.out.println("a for ascending order ");
    	        System.out.println("b for descending order ");
    	        System.out.println("c for only even elements ascending order");
    	        System.out.println("d for only even elements descending order");
    	        System.out.println("e for only odd elements ascending order");
    	        System.out.println("f for only odd elements descending order");
    	        System.out.println("g for only prime elements ascending order");
    	        System.out.println("h for only prime elements descending order");
    	        ch=sc.next().charAt(0);
    	        if(ch=='a'||ch=='A')
    	        {
    	        	System.out.println("Ascending order of elements "+Arrays.toString(Sorting.sortAscendingOrder(arr)) );
    	            break;
    	        }
    	        else  if(ch=='b'||ch=='B')
    	        {
    	        	System.out.println("Descending order of elements "+Arrays.toString(Sorting.sortDescendingOrder(arr)) );
    	            break;
    	        }
    	        else  if(ch=='c'||ch=='C')
    	        {
    	        	System.out.println(" Ascending order only even elements "+Arrays.toString(Sorting.sortOnlyEvenAscendingOrder(arr)) );
    	            break;
    	        }
    	        else  if(ch=='d'||ch=='D')
    	        {
    	        	System.out.println(" Descending  order only odd elements "+Arrays.toString(Sorting.sortOnlyEvenDescendingOrder(arr)));
    	            break;
    	        }
    	        else  if(ch=='e'||ch=='E')
    	        {
    	        	System.out.println(" Ascending order only  odd elements "+Arrays.toString(Sorting.sortOnlyOddAscendingOrder(arr)) );
    	            break;
    	        }
    	        else  if(ch=='f'||ch=='F')
    	        {
    	        	System.out.println("  Descending order only  odd elements "+Arrays.toString(Sorting.sortOnlyOddDescendingOrder(arr)) );
    	            break;
    	        }
    	        else  if(ch=='g'||ch=='G')
    	        {
    	        	System.out.println(" Ascending order only  prime elements "+Arrays.toString(Sorting.sortOnlyPrimeAscendingOrder(arr)) );
    	            break;
    	        }
    	        else  if(ch=='h'||ch=='H')
    	        {
    	        	System.out.println("  Descending order only  odd elements "+Arrays.toString(Sorting.sortOnlyPrimeDescendingOrder(arr)) );
    	            break;
    	        }
    	        else
    	        {
    	        	System.err.println("Invalid choice re enter ");
    	        }
    	      break;
        	case 6: System.out.println("press below");
        	        System.out.println("a. for left rotation ");
        	        System.out.println("b. for right rotation ");
        	        ch=sc.next().charAt(0);
        	       while(true)
        	       {
        	    	   if(ch=='a'||ch=='A')
           	        {
           	        	System.out.println("Enter n value to left rotate n times");
           	        	int n=sc.nextInt();
           	        	System.out.println(Arrays.toString(RotationOfElements.leftRotationN(arr, n)));
           	        	break;
           	        }
           	        else if(ch=='b'||ch=='B')
           	        {
           	        	System.out.println("Enter n value to right rotate n times");
           	        	int n=sc.nextInt();
           	        	System.out.println(Arrays.toString(RotationOfElements.rightRotationN(arr, n)));
           	        	break;
           	        }
           	        else
           	        {
           	        	System.err.println("Invalid choice re enter ");
     
           	        }
        	       }
        	       break;
        	case 7:System.out.println("frequency of array elements ");
        	       Frequency.frequencyOfElements(arr);
        	       break;
        	case 8:System.out.println("Thank you visit again ");
        		flag=false;
        	}    	      
        	
        }
}
}
