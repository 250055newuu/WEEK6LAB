public class Book extends Product {

    private String author;
    private String ISBN;

    public Book(int id, String name, double price, String author, String isbn) {
        super(id, name, price);
        this.author = author;
        this.ISBN = isbn;
    }

    public void getAuthorInfo() {
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
    }
}
