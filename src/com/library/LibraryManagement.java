package com.library;

import java.util.Scanner;

public class LibraryManagement {

	public static void main(String[] args) {
		System.out.println("Start using our app!!!");
		Scanner sc = new Scanner(System.in);
		LibraryService libraryService = new LibraryServiceImpl();

		boolean flag = true;
		while (flag) {
			System.out.println("1.Create Book");
			System.out.println("2.Update Book");
			System.out.println("3.Delete Book");
			System.out.println("4.Find Book by ID");
			System.out.println("5.Display All Books");
			System.out.println("6.EXIT");
			System.out.println("Choose any service between(1 - 6) ");
			while (!sc.hasNextInt()) {
			    System.out.println("Please enter a valid choice!");
			    sc.next();
			}
			int choice = sc.nextInt();

			switch (choice) {
			case 1: {
				System.out.println("Enter Book ID");
				
				while (!sc.hasNextInt()) {
			        System.out.println("Please enter a valid number!");
			        sc.next();
			    }
				int bookId = sc.nextInt();
				System.out.println("Enter Book Name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("Enter Book Author");
				String author = sc.nextLine();
				System.out.println("Enter Book Price");
				while (!sc.hasNextDouble()) {
				    System.out.println("Please enter a valid price!");
				    sc.next();
				}
				double price = sc.nextDouble();
				System.out.println("Enter Year");
				while (!sc.hasNextInt()) {
			        System.out.println("Please enter a valid number!");
			        sc.next();
			    }
				int year = sc.nextInt();

				Book book = new Book(bookId, name, author, price, year);
				libraryService.createBook(book);
				break;

			}
			case 2: {
				System.out.println("Enter Book ID");
				while (!sc.hasNextInt()) {
			        System.out.println("Please enter a valid number!");
			        sc.next();
			    }
				int bookId = sc.nextInt();
				System.out.println("Enter Book Name");
				sc.nextLine();
				String name = sc.nextLine();
				System.out.println("Enter Book Author");
				String author = sc.nextLine();
				System.out.println("Enter Book Price");
				while (!sc.hasNextDouble()) {
				    System.out.println("Please enter a valid price!");
				    sc.next();
				}
				double price = sc.nextDouble();
				System.out.println("Enter Year");
				while (!sc.hasNextInt()) {
			        System.out.println("Please enter a valid number!");
			        sc.next();
			    }
				int year = sc.nextInt();

				libraryService.updateBook(bookId, name, author, price, year);
				break;

			}
			case 3: {
				System.out.println("Enter Book ID");
				while (!sc.hasNextInt()) {
			        System.out.println("Please enter a valid number!");
			        sc.next();
			    }
				int bookId = sc.nextInt();
				libraryService.deleteBook(bookId);
				break;
			}
			case 4: {
				System.out.println("Enter Book ID");
				while (!sc.hasNextInt()) {
			        System.out.println("Please enter a valid number!");
			        sc.next();
			    }
				int bookId = sc.nextInt();
				libraryService.findBookById(bookId);
				break;
			}
			case 5: {
				libraryService.findAllBooks();
				break;
			}
			case 6: {
				System.out.println("Thank you! visit again.");
				flag = false;
				break;
			}

			default:
				System.out.println("Invalid choice choose again!!!");
			}

		}
		sc.close();
	}

}
