
package OOP;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookList bookList = new BookList();

        while (true) {
            System.out.println(
                "0. Exit" +
                "\n1. Add new book" +
                "\n2. Update book by ID" +
                "\n3. Delete book by ID" +
                "\n4. Find book by ID" +
                "\n5. Display all books" +
                "\nChoose an option: "
            );

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Choose book type:\n1. TextBook\n2. ReferenceBook");
                    int bookType = scanner.nextInt();
                    scanner.nextLine();
                    if (bookType == 1) {
                        TextBook tb = new TextBook();
                        bookList.addBook(tb);
                    } else if (bookType == 2) {
                        ReferenceBook rb = new ReferenceBook();
                        bookList.addBook(rb);
                    }
                    break;

                case 2:
                    System.out.print("Enter book ID to update: ");
                    bookList.updateBook(scanner.nextLine());
                    break;

                case 3:
                    System.out.print("Enter book ID to delete: ");
                    bookList.deleteBookById(scanner.nextLine());
                    break;

                case 4:
                    System.out.print("Enter book ID to find: ");
                    Book foundBook = bookList.findBookById(scanner.nextLine());
                    if (foundBook != null) {
                        foundBook.displayBook();
                    }
                    break;

                case 5:
                    bookList.displayAllBooks();
                    break;

                case 0:
                    System.out.println("Exit");
                    return;
            }
        }
    }
}