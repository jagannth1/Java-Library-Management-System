package com.library;


public class LibraryServiceImpl implements LibraryService {

	private Book[] books = new Book[10];
	private int count = 0;

	@Override
	public void createBook(Book book) {
		
		//checking duplicate book id
		  for (int i = 0; i < count; i++) {
		        if (books[i].getBookId() == book.getBookId()) {
		            System.out.println("Book ID already exists!");
		            return;
		        }
		    }
		  
		  //check library capacity
		if (count < books.length) {
			books[count] = book;
			count++;
			System.out.println("Book added successfully");
		} else {
			System.out.println("Sorry library is full!!!");
			return;
		}
	}

	@Override
	public void updateBook(int bookId, String bookName, String author, double price, int year) {
		System.out.println("Request for updating book!!!");

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				Book book = books[i];
				book.setBookName(bookName);
				book.setAuthor(author);
				book.setPrice(price);
				book.setYear(year);
				System.out.println("Book Updated Successfully");
				return;
			}
		}
		System.out.println("Book not found. Please provide a valid Book ID!");

	}

	@Override
	public void deleteBook(int bookId) {
		System.out.println("Request for delete book by Id");

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				for (int j = i; j < count - 1; j++) {
					books[j] = books[j + 1];
				}
				books[count - 1] = null;
				count--;
				System.out.println("Book deleted Successfully!!");
				return;
			}
		}
		System.out.println("Book not found. Please provide a valid Book ID!");

	}

	@Override
	public void findBookById(int bookId) {
		System.out.println("====================================");
		System.out.println("Request for find book by Id");

		for (int i = 0; i < count; i++) {
			if (bookId == books[i].getBookId()) {
				books[i].displayBook();
				System.out.println("===========================");
				return;

			}
		}

		System.out.println("Book not found. Please provide a valid Book ID!");

		System.out.println("====================================");

	}

	@Override
	public void findAllBooks() {
		System.out.println("==============================");
		System.out.println("Request for display all books");

		for (int i = 0; i < count; i++) {
			Book book = books[i];
			book.displayBook();
		}
		if (count == 0) {
			System.out.println("Library is empty!!");
		}
		System.out.println("==============================");
	}

}
