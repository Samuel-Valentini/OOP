public class Book {

    public String title;
    public String author;
    public int pagesNumber;

    public Book (String _title, String _author, int _pagesNumber) {
        this.title=_title;
        this.author=_author;
        this.pagesNumber=_pagesNumber;
    }

    public void print() {
        System.out.println();
        System.out.println("Titolo: "+this.title);
        System.out.println("Autore: "+this.author);
        System.out.println("Numero di pagine: "+this.pagesNumber);
        System.out.println();
    }


}
