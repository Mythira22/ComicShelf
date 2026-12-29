public class Shelf {
    protected static class Node{
        ComicBook comicBook;
        Node next;
        Node(ComicBook comicBook){
            this.comicBook = comicBook;
            this.next = null;
        }
    }
    protected Node head;

    public Shelf(){
        this.head = null;
    }

    public void addBook(String title, String author, String isbn_number, double price, boolean isRead){
        ComicBook comicBook = new ComicBook(title, author, isbn_number, price, isRead);
        Node newNode = new Node(comicBook);
        if(this.head == null){
            this.head = newNode;
        }else{
            Node current = this.head;
            while (current.next != null){
                current =current.next ;
            }
            current.next = newNode;
        }

    }
    //Remove the book
    public void removeBook(String keyword){
        if (this.head == null){
            System.out.println("Shelf is empty");
            return;
        }
        Node current = this.head;
        if (this.head.comicBook.getTitle().equalsIgnoreCase(keyword) || this.head.comicBook.getIsbnNumber().equalsIgnoreCase(keyword)){
            this.head = this.head.next;
            return;
        }
        while (current.next != null){
            if (current.next.comicBook.getTitle().equalsIgnoreCase(keyword) || current.next.comicBook.getIsbnNumber().equalsIgnoreCase(keyword)){
                current.next = current.next.next;
                return;
            }
            current = current.next;
            System.out.println("Book not found: " + keyword);

        }
    }
    public ComicBook findBook(String keyword){
        if (this.head == null){
            System.out.println("Shelf is empty");
            return null;
        }
        Node current = this.head;
        while (current != null){
            if (current.comicBook.getTitle().equalsIgnoreCase(keyword)  || current.comicBook.getIsbnNumber().equalsIgnoreCase(keyword)){
                return current.comicBook;
            }
            current = current.next;
        }
        return null;
    }

    public void printShelf(){
        if (this.head == null){
            System.out.println("Shelf is empty");
            return;
        }
        Node current = this.head;
        while (current != null){
            System.out.println(current.comicBook);
            current = current.next;
        }
    }
}
