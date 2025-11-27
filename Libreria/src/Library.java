import java.util.LinkedList;

public class Library {

    private LinkedList<Book> books;

    public Library() {
        books = new LinkedList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public LinkedList<Book> getLoanedBooks() {
        LinkedList<Book> loaned = new LinkedList<>();

        for (Book b : books) {
            if (b.isLoaned()) {
                loaned.add(b);
            }
        }

        return loaned;
    }

    public LinkedList<Book> getAvailableBooks() {
        LinkedList<Book> available = new LinkedList<>();

        for (Book b : books) {
            if (!b.isLoaned()) {
                available.add(b);
            }
        }

        return available;
    }

    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public boolean loanBook(String title) {
        Book book = searchBook(title);
        if (book != null && !book.isLoaned()) {
            book.loan();
            return true;
        }
        return false;
    }

    public boolean returnBook(String title) {
        Book book = searchBook(title);
        if (book != null && book.isLoaned()) {
            book.returnBook();
            return true;
        }
        return false;
    }
}
