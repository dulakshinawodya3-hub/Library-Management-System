import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Undo Delete");
            System.out.println("9. Sort Books");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                 case 1:

                     System.out.print("Enter Book ID: ");
                     int bookId = scanner.nextInt();
                     scanner.nextLine();

                     System.out.print("Enter ISBN: ");
                     String isbn = scanner.nextLine();

                     System.out.print("Enter Title: ");
                     String title = scanner.nextLine();

                     System.out.print("Enter Author: ");
                     String author = scanner.nextLine();

                     System.out.print("Enter Category: ");
                     String category = scanner.nextLine();

                     System.out.print("Enter Publication Year: ");
                     int publicationYear = scanner.nextInt();

                     System.out.print("Enter Total Copies: ");
                     int totalCopies = scanner.nextInt();

                     System.out.print("Enter Available Copies: ");
                     int availableCopies = scanner.nextInt();

                     Book book = new Book(
                             bookId,
                             isbn,
                             title,
                             author,
                             category,
                             publicationYear,
                             totalCopies,
                             availableCopies
                    );

                    library.addBook(book);

                    break;
                    

                 case 2:
                     library.viewAllBooks();
                     break;
                
                 case 3:

                     System.out.print("Enter Book ID to search: ");
                     int searchId = scanner.nextInt();

                     Book foundBook = library.searchBookById(searchId);

                     if (foundBook != null) {
                            System.out.println("\nBook Found:");
                            System.out.println(foundBook);
                     } else {
                            System.out.println("Book not found.");
                     }

                     break;

                     case 4:

                     System.out.print("Enter Book ID to update: ");
                     int updateId = scanner.nextInt();
                     scanner.nextLine();

                     System.out.print("Enter New Title: ");
                     String newTitle = scanner.nextLine();

                     System.out.print("Enter New Author: ");
                     String newAuthor = scanner.nextLine();

                     System.out.print("Enter New Category: ");
                     String newCategory = scanner.nextLine();

                     System.out.print("Enter New Publication Year: ");
                     int newPublicationYear = scanner.nextInt();

                     System.out.print("Enter New Total Copies: ");
                     int newTotalCopies = scanner.nextInt();

                     System.out.print("Enter New Available Copies: ");
                     int newAvailableCopies = scanner.nextInt();

                     library.updateBook(
                     updateId,
                     newTitle,
                     newAuthor,
                     newCategory,
                     newPublicationYear,
                     newTotalCopies,
                     newAvailableCopies
                     );

                     break;
                 case 5:

                     System.out.print("Enter Book ID to delete: ");
                     int deleteId = scanner.nextInt();

                        library.deleteBook(deleteId);

                     break;

                 case 6:

                     System.out.print("Enter Book ID to borrow: ");
                     int borrowId = scanner.nextInt();

                     library.borrowBook(borrowId);

                     break;

                 case 7:

                     System.out.print("Enter Book ID to return: ");
                     int returnId = scanner.nextInt();

                     library.returnBook(returnId);

                     break;

                 case 8:

                     library.undoDelete();

                     break;

                 case 9:

                     library.sortBooksByTitle();
                     library.viewAllBooks();

                     break;

                 case 10:
                     System.out.println("Thank you for using the Library Management System.");
                     break;

                 default:
                     System.out.println("Invalid choice.");
            }
 
       } while (choice != 10);
    }
}