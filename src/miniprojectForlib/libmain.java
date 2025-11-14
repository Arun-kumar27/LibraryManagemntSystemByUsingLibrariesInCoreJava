package miniprojectForlib;

import java.util.Scanner;

public class libmain
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		libraryorg l1=new libraryorg();
		boolean start=true;
		while(start)
		{
		System.out.println("Enterv your choice:\n1.Add the book\n2Display the book\n3.Search the book id\n4.Search by Author book\n5.update cost by book id\n6.Remove book by id\n7.Exit for login page");
		int choice=sc.nextInt();
		switch(choice)
		{
		case 1:
		{
			System.out.println("Enter bookId:");
			int bookid=sc.nextInt();
			System.out.println("Enter author name:");
			String name=sc.next();
			System.out.println("Enter book title:");
			String title=sc.next();
			System.out.println("Ente Number of pages:");
			int pages=sc.nextInt();
			System.out.println("Enter the cost of the book:");
			int cost=sc.nextInt();
			l1.addBook(new book(title, name, cost, pages, bookid));
			System.out.println("===========================================");

		}
		break;
		case 2:
		{
			l1.displayBooks();
		}
		break;
		case 3:
		{
			System.out.println("Enter the bood id to search book");
			int bookid=sc.nextInt();
			l1.searchBook(bookid);
		}
		break;
		case 4:
		{
			System.out.println("Enter the book name and search Book");
			String name=sc.next();
			l1.searchBook(name);
		}
		break;
		case 5:
		{
			System.out.println("enter book id to update the cost");
			int id=sc.nextInt();
			System.out.println("enter new cost");
			int newcost=sc.nextInt();
			l1.updatecost(id, newcost);

		}
		break;
		case 6:
		{
			System.out.println("Enter the id and remove the book");
			int id=sc.nextInt();
			l1.removeBook(id);
		}
		break;
		case 7:
		{
			start= false;
			System.out.println("Thank you");
		}
		break;
		default:System.out.println("Enter the valid choice");
		}
	}
	
}
}

