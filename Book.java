public class Book {
    // Attributes
    private int bookId;
    private String isbn;
    private String title;
    private String author;
    private String category;
    private int publicationYear;
    private int totalCopies;
    private int availableCopies;


// Constructor
public Book(int bookId, String isbn, String title, String author,
            String category, int publicationYear,
            int totalCopies, int availableCopies) {

    this.bookId = bookId;
    this.isbn = isbn;
    this.title = title;
    this.author = author;
    this.category = category;
    this.publicationYear = publicationYear;
    this.totalCopies = totalCopies;
    this.availableCopies = availableCopies;
}

// Getter Methods
public int getBookId() {
    return bookId;
}

public String getIsbn() {
    return isbn;
}

public String getTitle() {
    return title;
}

public String getAuthor() {
    return author;
}

public String getCategory() {
    return category;
}

public int getPublicationYear() {
    return publicationYear;
}

public int getTotalCopies() {
    return totalCopies;
}

public int getAvailableCopies() {
    return availableCopies;
}

// Setter Methods
public void setBookId(int bookId) {
    this.bookId = bookId;
}

public void setIsbn(String isbn) {
    this.isbn = isbn;
}

public void setTitle(String title) {
    this.title = title;
}

public void setAuthor(String author) {
    this.author = author;
}

public void setCategory(String category) {
    this.category = category;
}

public void setPublicationYear(int publicationYear) {
    this.publicationYear = publicationYear;
}

public void setTotalCopies(int totalCopies) {
    this.totalCopies = totalCopies;
}

public void setAvailableCopies(int availableCopies) {
    this.availableCopies = availableCopies;
}

// toString() Method
@Override
public String toString() {
    return "Book ID: " + bookId +
            "\nISBN: " + isbn +
            "\nTitle: " + title +
            "\nAuthor: " + author +
            "\nCategory: " + category +
            "\nPublication Year: " + publicationYear +
            "\nTotal Copies: " + totalCopies +
            "\nAvailable Copies: " + availableCopies;
}
}
