package mylab.library.entity;

public class Book {
	private String title;    // 제목
	private String author;   // 저자
	private String isbn;    // ISBN
	private int publishYear;  // 출판년도
	private boolean isAvailable = true;   // 대출상태
	
	public Book() {
		
	}
	
	public Book(String title, String author, String isbn, int publishYear) {
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.publishYear = publishYear;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setAuthor(String author) {
		this.author = author;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	public String getIsbn() {
		return isbn;
	}
	
	public void setPublishYear(int publishYear) {
		this.publishYear = publishYear;
	}
	
	public int getPublishYear() {
		return publishYear;
	}
	
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
	public boolean getIsAvailable() {
		return isAvailable;
	}
}
