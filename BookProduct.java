package products;

/**
 * Book product class with specific attributes like author and ISBN
 */
public class BookProduct extends Product {
    private String author;
    private String isbn;
    private String publisher;
    private int publicationYear;

    public BookProduct(String name, double price, String description, 
                      int stockQuantity, String author, String isbn, 
                      String publisher, int publicationYear) {
        super(name, price, description, stockQuantity);
        this.author = author;
        this.isbn = isbn;
        this.publisher = publisher;
        this.publicationYear = publicationYear;
    }

    // Getters
    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    // Setters
    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    @Override
    public String getProductType() {
        return "Book";
    }

    @Override
    public String toString() {
        return String.format("%s: \"%s\" by %s [ID: %s] - $%.2f | Stock: %d | ISBN: %s | Publisher: %s (%d)",
                getProductType(), name, author, id, price, stockQuantity, isbn, publisher, publicationYear);
    }
}

