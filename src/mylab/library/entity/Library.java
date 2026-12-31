package mylab.library.entity;

import java.util.List;
import java.util.ArrayList;

public class Library {
	// List 순서 o, 중복 o
	private List<Book> books = new ArrayList<>();
	
	// 책 추가
	public void addBook(Book book) {
		books.add(book);
	}
	// 책 제목으로 검색
	public Book findByTitle(String title) {
		for(Book target : books) {
			if(target.getTitle().equals(title)) {
				return target;
			}
		}
		return null;
	}
	
	// 해당 저자가 작성한 책 전부 찾아서 List로 반환
	public List<Book> findByAuthor(String author) {
		List<Book> list = new ArrayList<>();
		for(Book target : books) {
			if(target.getAuthor().equals(author)) {
				list.add(target);
			}
		}
		return list;
	}
	
	// isbn로 찾기
	public Book findByISBN(String isbn) {
		for(Book target : books) {
			if(target.getIsbn().equals(isbn)) 
				return target;
		}
		return null;
	}
	
	// isbn으로 도서 대출
	public boolean checkOutBook(String isbn) {
		for(Book target : books) {
			if(target.getIsbn().equals(isbn)) {
				target.setIsAvailable(false); // 대출 불가능 상태로
				return true; // 대출 성공
			}
		}
		return false; // 대출 실패
	}
	
	// isbn으로 도서 반납
	public boolean returnBook(String isbn) {
		for(Book target : books) {
			if(target.getIsbn().equals(isbn)) {
				target.setIsAvailable(true);  //대출 가능 상태로 만들기
				return true; //반납 성공
			}
		}
		return false; // 반납 실패
	}
}
