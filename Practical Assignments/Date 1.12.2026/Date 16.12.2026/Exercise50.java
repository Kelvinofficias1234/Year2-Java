class LibraryBook {
    private String title;
    private boolean available;

    public LibraryBook(String title, boolean available) {
        this.title = title;
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("Borrowed: " + title);
        } else {
            System.out.println("Not available: " + title);
        }
    }

    public void returnBook() {
        available = true;
        System.out.println("Returned: " + title);
    }
}

public class Exercise50 {
    public static void main(String[] args) {
        LibraryBook[] books = {
            new LibraryBook("Java Fundamentals", true),
            new LibraryBook("Data Structures", true),
            new LibraryBook("Software Engineering", true)
        };

        System.out.println("Before borrowing:");
        for (LibraryBook b : books) {
            System.out.println(b.getTitle() + " - Available: " + b.isAvailable());
        }

        books[1].borrowBook();

        System.out.println("\nAfter borrowing:");
        for (LibraryBook b : books) {
            System.out.println(b.getTitle() + " - Available: " + b.isAvailable());
        }
    }
}
