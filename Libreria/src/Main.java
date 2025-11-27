public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Book("Orgullo y prejuicio", "Jane Austen"));
        library.addBook(new Book("1984", "George Orwell"));
        library.addBook(new Book("Cien Años de Soledad", "Gabriel García Márquez"));

        System.out.println("Libros disponibles inicialmente:");
        for (Book b : library.getAvailableBooks()) {
            System.out.println(b);
        }

        System.out.println("\n Prestando '1984'...");
        library.loanBook("1984");

        System.out.println("\n Libros disponibles:");
        for (Book b : library.getAvailableBooks()) {
            System.out.println(b);
        }

        System.out.println("\n Libros prestados:");
        for (Book b : library.getLoanedBooks()) {
            System.out.println(b);
        }

        System.out.println("\n Devolviendo '1984'...");
        library.returnBook("1984");

        System.out.println("\n Libros disponibles nuevamente:");
        for (Book b : library.getAvailableBooks()) {
            System.out.println(b);
        }
    }
}
