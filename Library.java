import java.util.ArrayList;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Library {

    // Data Structures
    private ArrayList<Book> books;
    private Stack<Book> deletedBooks;
    private Queue<Integer> waitingList;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        deletedBooks = new Stack<>();
        waitingList = new LinkedList<>();
    }

    // Add Book
public void addBook(Book book) {
    books.add(book);
    System.out.println("Book added successfully!");
}

// View All Books
public void viewAllBooks() {

    if (books.isEmpty()) {
        System.out.println("No books available.");
        return;
    }

    for (Book book : books) {
        System.out.println(book);
        System.out.println("----------------------------");
    }
}

// Search Book by ID
public Book searchBookById(int bookId) {

    for (Book book : books) {

        if (book.getBookId() == bookId) {
            return book;
        }

    }

    return null;
}

// Update Book
public void updateBook(
        int bookId,
        String newTitle,
        String newAuthor,
        String newCategory,
        int newPublicationYear,
        int newTotalCopies,
        int newAvailableCopies) {

    Book book = searchBookById(bookId);

    if (book != null) {

        book.setTitle(newTitle);
        book.setAuthor(newAuthor);
        book.setCategory(newCategory);
        book.setPublicationYear(newPublicationYear);
        book.setTotalCopies(newTotalCopies);
        book.setAvailableCopies(newAvailableCopies);

        System.out.println("Book updated successfully!");
        
    } else {
        System.out.println("Book not found.");
    }
}

// Delete Book
public void deleteBook(int bookId) {
    Book book = searchBookById(bookId);
    if (book != null) {
        deletedBooks.push(book);
        books.remove(book);
        System.out.println("Book deleted successfully!");
    } else {
        System.out.println("Book not found.");
    }
}

// Undo Delete
public void undoDelete() {

    if (!deletedBooks.isEmpty()) {

        Book book = deletedBooks.pop();
        books.add(book);

        System.out.println("Book restored successfully!");

    } else {
        System.out.println("No deleted books to restore.");
    }
}

// Borrow Book
public void borrowBook(int bookId) {

    Book book = searchBookById(bookId);

    if (book != null) {

        if (book.getAvailableCopies() > 0) {
            book.setAvailableCopies(book.getAvailableCopies() - 1);
            System.out.println("Book borrowed successfully!");
        } else {
            waitingList.offer(bookId);
            System.out.println("No copies available.");
            System.out.println("Book added to waiting list.");
        }

    } else {
        System.out.println("Book not found.");
    }
}

// Return Book
public void returnBook(int bookId) {

    Book book = searchBookById(bookId);

    if (book != null) {

        if (book.getAvailableCopies() < book.getTotalCopies()) {

            book.setAvailableCopies(book.getAvailableCopies() + 1);
            System.out.println("Book returned successfully!");

            if (!waitingList.isEmpty()) {
               waitingList.poll();
               System.out.println("Next person in the waiting list can borrow the book.");
}
        } else {
            System.out.println("All copies are already in the library.");
        }

    } else {
        System.out.println("Book not found.");
    }
}

// Sort Books by Title
public void sortBooksByTitle() {

    for (int i = 0; i < books.size() - 1; i++) {

        for (int j = 0; j < books.size() - i - 1; j++) {

            if (books.get(j).getTitle().compareToIgnoreCase(books.get(j + 1).getTitle()) > 0) {

                Book temp = books.get(j);
                books.set(j, books.get(j + 1));
                books.set(j + 1, temp);

            }
        }
    }

    System.out.println("Books sorted successfully!");

}

}