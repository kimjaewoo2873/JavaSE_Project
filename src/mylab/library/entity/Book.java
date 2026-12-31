package mylab.library.entity;

public class Book {
	private String title;    // 제목
	private String author;   // 저자
	private String isbn;    // ISBN
	private int publishYear;  // 출판년도
	private boolean isAvailable = true;   // 대출 가능 상태: true , 불능 상태: false
	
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
	
	public boolean checkOut() { // 중복 대출 방지 & 상태 변
		if(this.isAvailable == true)  {// 대출 가능 상태 확
			this.isAvailable = false; // 대출 후, 대출 불가능 상태로 바꿈  
			return true;
		}
		else {          // 대출 불가능 상태  
			return false;
		}
	}
	
	public void returnBook() { 
		this.isAvailable = true;   // 도서 대출 가능하게 바
	}
	
	public String toString() {
		String available = "";
		if(this.isAvailable == true)
			available = "가능";
		else 
			available = "대출 중";
		
		return "책 제목: " + this.title + "\t저자: " + this.author + "\tISBN: " 
				+ this.isbn + "\t출판년도: " + this.publishYear + "\t대출 가능 여부: " 
				+ available;
	}
}

