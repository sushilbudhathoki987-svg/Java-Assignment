class LibraryItem {
    String title;
    String author;
    String id;

    LibraryItem(String title, String author, String id) {
        this.title = title;
        this.author = author;
        this.id = id;
    }

    void getInfo() {
        System.out.println(title + " by " + author + " (ID: " + id + ")");
    }
}

class Book extends LibraryItem {
    private String genre;

    Book(String title, String author, String id, String genre) {
        super(title, author, id);
        this.genre = genre;
    }

    @Override
    void getInfo() {
        System.out.println("[Book] " + title + " by " + author + " | Genre: " + genre + " | ID: " + id);
    }
}

class Magazine extends LibraryItem {
    private String publicationFrequency;

    Magazine(String title, String author, String id, String publicationFrequency) {
        super(title, author, id);
        this.publicationFrequency = publicationFrequency;
    }

    @Override
    void getInfo() {
        System.out.println("[Magazine] " + title + " | Frequency: " + publicationFrequency + " | ID: " + id);
    }
}

class Newspaper extends LibraryItem {
    private int issueNumber;

    Newspaper(String title, String author, String id, int issueNumber) {
        super(title, author, id);
        this.issueNumber = issueNumber;
    }

    @Override
    void getInfo() {
        System.out.println("[Newspaper] " + title + " | Issue #" + issueNumber + " | ID: " + id);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        LibraryItem[] catalog = {
            new Book("The Silent Patient", "Alex Michaelides", "B-001", "Thriller"),
            new Magazine("National Geographic", "Various", "M-014", "Monthly"),
            new Newspaper("The Daily Herald", "Various", "N-220", 4521)
        };

        for (LibraryItem item : catalog) {
            item.getInfo();
        }
    }
}
