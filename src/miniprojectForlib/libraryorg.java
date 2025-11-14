package miniprojectForlib;

import java.util.ArrayList;
import java.util.Iterator;

public class libraryorg 
{
	private book b;
	private ArrayList<book>Book=new ArrayList<book>();
	public void  addBook(book b)
	{
		Book.add(b);
		System.out.println(b.getTitle()+"Book added Sucessfully");
	}
	public void displayBooks()
	{
		boolean isFound=false;
		if(Book.isEmpty())
		{
			System.out.println("No books are added");
		}
		else
		{
			for(book b:Book)
			{
				b.display();
				isFound=true;
				
			}
		}
	}
	public void searchBook(int id)
	{
		boolean isFound=false;
		if(Book.isEmpty())
		{
			System.out.println("No books are present");
		}
		else
		{
			for(book b:Book)
			{
				if(b.getBookId()==id)
				{
					System.out.println("Book title is:"+b.getTitle());
					isFound=true;
				}
			}
			if(isFound==false)
			{
			System.out.println("You enterd invalid id");
			}
		}
	}
	public void searchBook(String name)
	{
		boolean isFound=false;
		if(Book.isEmpty())
		{
			System.out.println("No books are found");
		}
		else
		{
			for(book b:Book)
			{
				if(b.getAuthor().equals(name))
				{
					System.out.println("Book title is:"+b.getTitle());
				}
			}
			if(isFound==false)
			{
				System.out.println("you enterd invalid data");
			}
		}
	}
	public void updatecost(int id ,int newcost)
	{
		boolean isupdate=false;
		if(Book.isEmpty())
		{
			
			System.out.println("no books are found");
		}
		else
		{
			{
			for(book b:Book)
			{
				if(b.getBookId()==id)
				{
				b.setCost(newcost);
				isupdate=true;
				}
			}
		}
		if(isupdate==false)
			{
			System.out.println("you entered inavalid data");
			}
		}
	}
	public void removeBook(int id)
	{
		Iterator<book>itr=Book.iterator();
		if(Book.isEmpty())
		{
			System.out.println("No books are removed");
		}
		else
		{
			while(itr.hasNext())
			{
				book b1=itr.next();
				if(b1.getBookId()==id)
				{
					itr.remove();
					System.out.println("Book is removed successfully");
				}
			}
				
		}
	}
}
	
	


	
