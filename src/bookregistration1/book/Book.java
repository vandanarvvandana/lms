package bookregistration1.book;

public class Book {
	private String bkIson;
	private String author;
	private String title;
	private String yearpub;
	public Book(String isbn, String author2, String title2, String year) {
		// TODO Auto-generated constructor stub
	}
	public String getBkIson() {
		return bkIson;
	}
	public void setBkIson(String bkIson) {
		this.bkIson = bkIson;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getYearpub() {
		return yearpub;
	}
	public void setYearpub(String yearpub) {
		this.yearpub = yearpub;
	}
	@Override
	public String toString() {
		return "Book [bkIson=" + bkIson + ", author=" + author + ", title=" + title + ", yearpub=" + yearpub + "]";
	}
	
	
	

}
