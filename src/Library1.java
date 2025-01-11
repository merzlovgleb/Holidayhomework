
import java.util.ArrayList;
import java.util.List;

 class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void printAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Библиотека пуста");
        } else {
            System.out.println("Список книг в библиотеке:");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }
}

public class Library1 {
    public static void main(String[] args) {
        Library library = new Library();
        Book book1 = new Book("1984", "George Orwell", 1949);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 1960);
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.printAllBooks();
    }
}


