public class main {
    public static void main(String[] args) {
        MarvelShelf shelf = new MarvelShelf();
        shelf.addBook("Daredevil:Sarı","Jeph Loeb","9789756129432",480,true);
        shelf.addBook("Batman:Bitmeyen Cadılar Bayramı","Jeph Loeb","9781401232597",600,true);
        shelf.addBook("Daredevil By Chip Zdarsky Omnibus Vol1","Chip Zdarsky","9781302956219",4475,true);

        shelf.printShelf();

    }

}
