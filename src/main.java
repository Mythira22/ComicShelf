public class main {
    public static void main(String[] args) {
        Shelf shelf = new Shelf();
        System.out.println("===Original Shelf===\n");
        shelf.addBook("Daredevil:Sarı","Jeph Loeb","9789756129432",480,true);
        shelf.addBook("Batman:Bitmeyen Cadılar Bayramı","Jeph Loeb","9781401232597",600,true);
        shelf.addBook("Daredevil By Chip Zdarsky Omnibus Vol1","Chip Zdarsky","9781302956219",4475,true);

        shelf.printShelf();

        shelf.removeBook("Daredevil:Sarı");
        shelf.removeBook("Daredevil Punisher");


        System.out.println("===After Operations===\n");

        ComicBook found = shelf.findBook("Batman:Bitmeyen Cadılar Bayramı");
        if (found != null) {
            System.out.println("The book has been found: " + found.getTitle() + "\n");
        }else{
            System.out.println("The book has NOT been found\n");
        }
        shelf.printShelf();

    }

}
