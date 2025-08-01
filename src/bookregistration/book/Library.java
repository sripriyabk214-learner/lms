package bookregistration.book;

import java.util.Scanner;

public class Library 
{

	public static void main(String[] args) {
		BookRegistration lib=new BookRegistration();
		Scanner sc=new Scanner(System.in);
        while(true)
        {
        	System.out.println("\n 1.Add Book");
        	System.out.println("\n 2.Remove Book");
        	System.out.println("\n 3.Search Book");
        	System.out.println("\n 4.Display Book");
        	System.out.println("\n 5.Exit Book");
        	System.out.println("Enter your choice");
        	int ch=sc.nextInt();
        	sc.nextLine();
        	switch(ch)
        	{
        	case 1:
        	{
        		lib.addBook();
        		break;
        	}
        	case 2:
        	{
        		System.out.println("Enter the isbn");
        		String isbn=sc.nextLine();
        		lib.removebook(isbn);
        		break;
        	}
        	case 3:
        	{
        		System.out.println("Enter the number to be searched");
        		String isbn=sc.nextLine();
        		Book b=lib.search(isbn);
        		if(b!=null)
        		{
        			System.out.println(b);
        		}
        		else
        		{
        		System.out.println("Book not found");	
        		}
        		
        	}
        	case 4:
        	{
        		lib.printall();
        		break;
        	}
        	case 5:
        	{
        		System.exit(0);
        		break;
        	}
        	default:
        		throw new IllegalArgumentException("Unexpected");
        	}
        }
	}
}



