package miniprojectForlib;

import java.io.Serializable;

public class book implements Serializable
{
	private String title;
	private String author;
	private int cost;
	private int NoOfPages;
	private int BookId;
	
	public book() 
	{
		
	}

	public book(String title, String author, int cost, int noOfPages, int bookId)
	{
		
		this.title = title;
		this.author = author;
		this.cost = cost;
		this.NoOfPages = noOfPages;
		this.BookId = bookId;
	}

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title) 
	{
		this.title = title;
	}

	public String getAuthor()
	{
		return author;
	}

	public void setAuthor(String author) 
	{
		this.author = author;
	}

	public int getCost() 
	{
		return cost;
	}

	public void setCost(int cost) 
	{
		this.cost = cost;
	}

	public int getNoOfPages() 
	{
		return NoOfPages;
	}

	public void setNoOfPages(int noOfPages) 
	{
		NoOfPages = noOfPages;
	}

	public int getBookId() {
		return BookId;
	}

	public void setBookId(int bookId)
	{
		BookId = bookId;
	}
	public void display()
	{
		System.out.println("Title of the book:"+getTitle());
		System.out.println("Author of the book:"+getAuthor());
		System.out.println("Cost of the book:"+getCost());
		System.out.println("number of pages:"+getNoOfPages());
		System.out.println("ID of the book:"+getBookId());
	}

	@Override
	public String toString()
	{
		return "\n book title=" + title + "\n author=" + author + "\n cost=" + cost + "\n NoOfPages=" + NoOfPages
				+ "\n BookId=" + BookId;
	}
	
}
