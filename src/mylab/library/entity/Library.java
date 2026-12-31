package mylab.library.entity;

import java.util.List;
import java.util.ArrayList;

public class Library {
	// List 순서 o, 중복 o
	private List<Book> books = new ArrayList<>();
	private String name;
	
	public Library(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	// 책 추가
	public void addBook(Book book) {
		books.add(book);
		System.out.println("도서가 추가되었습니다: " + book.getTitle());
	}
	// 책 제목으로 검색
	public Book findBookByTitle(String title) {
		for(Book target : books) {
			if(target.getTitle().equals(title)) {
				return target;
			}
		}
		return null;
	}
	
	// 해당 저자가 작성한 책 전부 찾아서 List로 반환
	public List<Book> findBooksByAuthor(String author) {
		List<Book> list = new ArrayList<>();
		for(Book target : books) {
			if(target.getAuthor().equals(author)) {
				list.add(target);
			}
		}
		return list;
	}
	
	// isbn로 책 찾기
	public Book findBookByISBN(String isbn) {
		for(Book target : books) {
			if(target.getIsbn().equals(isbn)) 
				return target;
		}
		return null;
	}
	
	// isbn으로 도서 대출
	public boolean checkOutBook(String isbn) {
		for(Book target : books) {
			if(target.getIsbn().equals(isbn) && target.checkOut()) { // 대출 가능 상태인지도 확인  
				return true; // 대출 성공
			}
		}
		return false; // 대출 실패
	}
	
	// isbn으로 도서 반납
	public boolean returnBook(String isbn) {
		for(Book target : books) {
			if(target.getIsbn().equals(isbn) && !(target.getIsAvailable())) {
				target.returnBook();
				return true; //반납 성공
			}
		}
		return false; // 반납 실패
	}
	
	// 대출 가능 도서 객체    
	public List<Book> getAvailableBooks() {
		List<Book> list = new ArrayList<>();
		for(Book book : books) {
			if(book.getIsAvailable() == true) {
				list.add(book);
			}
		}
		return list;
	}
	
	// 전체 도서
	public List<Book> getAllBooks() {
		return books;
	}
	
	// 도서 수 통계  
	public int getTotalBooks() {
		int num = 0;
		for(Book book : books) {
				num++;
		}
		return num;
	}
	
	//대출 가능 도서 객체 수  
	public int getAvailableBooksCount() {
		int num = 0;
		for(Book book : books) {
			if(book.getIsAvailable() == true) {
				num++;
			}
		}
		return num;
	}
	
	//현재 대출 중인 도서 수
	public int getBorrowedBooksCount() {
		int num = 0;
		for(Book book : books) {
			if(book.getIsAvailable() == false) {
				num++;
			}
		}
		return num;
	}
	
}
