public class Book {
    public String title;
    public String author;
    public double price;

    public Book(){

    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}
