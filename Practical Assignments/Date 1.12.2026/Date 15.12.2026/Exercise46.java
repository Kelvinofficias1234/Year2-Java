class BookItem {
    public String title;
    public String author;
    public int pages;

    public BookItem(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    public void display() {
        System.out.println(title + " by " + author + " (" + pages + " pages)");
    }
}

public class Exercise46 {
    public static void main(String[] args) {
        BookItem b1 = new BookItem("Java Basics", "Author A", 220);
        BookItem b2 = new BookItem("OOP in Depth", "Author B", 340);
        b1.display();
        b2.display();
    }
}
