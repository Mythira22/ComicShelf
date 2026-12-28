public class MarvelShelf {
    private static class Node{
        ComicBook comicBook;
        Node next;
        Node(ComicBook comicBook){
            this.comicBook = comicBook;
            this.next = null;
        }
    }
    private  Node head;

    public MarvelShelf(){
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
