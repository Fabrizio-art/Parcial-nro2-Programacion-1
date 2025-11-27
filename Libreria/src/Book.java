public class Book {
    private String title;
    private String author;
    private boolean loaned;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.loaned = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isLoaned() {
        return loaned;
    }

    public void loan() {
        this.loaned = true;
    }

    public void returnBook() {
        this.loaned = false;
    }

    @Override
    public String toString() {
        return title + " - " + author + (loaned ? " (Prestado)" : " (Disponible)");
    }
}
