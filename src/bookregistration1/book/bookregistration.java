package bookregistration1.book;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class bookregistration {
	
	
	private HashMap<String, Book> bk= new HashMap<String, Book>();
	
	void addbook()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enterthe Isbn");
		String isbn=sc.next();
		System.out.println(" Enter the author");
		String author=sc.next();
		System.out.println("enter the title");
		String title=sc.next();
		System.out.println("enter Year");
		String year=sc.next();
		Book b=new Book(isbn, author, title, year);
		if(!bk.containsKey(isbn))
		{
			bk.put(isbn, b);
		}
		else
		{
			System.out.println("Book already exist");
		}
		
	
	}
	void removebook(String isbn)
	{
		if(bk.containsKey(isbn))
		{
			bk.remove(isbn);
			System.out.println("book is Removed");
			
		}
		else
		{
			System.out.println("No Book found");
		}
	}
		Book search(String isbn)
		{
			return bk.get(isbn);
		}
		void printall()
		{
			System.out.println(this.bk);
		}
	}
	