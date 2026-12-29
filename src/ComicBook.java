public class ComicBook {
    private String title;
    private String author;
    private String isbn_number;
    private double price;
    private boolean isRead;

    public ComicBook(String title, String author, String isbn_number, double price, boolean isRead) {
        this.title = title;
        this.author = author;
        this.isbn_number = isbn_number;
        this.price = price;
        this.isRead = isRead;
    }

    public String getTitle() {
        return title;
    }
    public String getIsbnNumber() {
        return isbn_number;
    }

    @Override
    public String toString() {
        return"Title: " + title + "\nAuthor: "+ author + "\nISBN: " + isbn_number + "\nPrice: " + price + "\nIsRead: " + isRead + "\n";
    }

}
