
import java.util.ArrayList;
import java.util.List;

public class LibraryMain {
    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Book("1984", "George Orwell", 1949));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee", 1960));
        library.addBook(new Book("Маленький принц", "Антуан де Сент-Экзюпери", 1943));
       

        library.addBook(new EBook("The Great Gatsby", "F. Scott Fitzgerald", 1925, 1.5, "PDF"));
        library.addBook(new EBook("To Kill a Mockingbird", "F. Harper Lee", 1960, 1.5,"EPUB"));
        library.addBook(new EBook("Clean Code", "Robert C. Martin", 2008, 2.3, "EPUB"));

        System.out.println("Все книги в библиотеке:");
        library.printAllBooks();


        System.out.println("\nЭлектронные книги в библиотеке:");
        library.printOnlyEBooks();
    }

    public static interface Printable {
        void printInfo ();

    }
}

class Library {
    private List<Book> books;
     private Library library;
    private MyArrayList<LibraryMain.Printable> items;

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
            Book book1 = new Book("1984", "George Orwell", 1949) {
                @Override
                public void printInfo() {

                }
            };
            Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 1960) {
                @Override
                public void printInfo() {

                }
            };
            Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925) {
                @Override
                public void printInfo() {

                }
            };
            EBook book4 = new EBook("The Great Gatsby", "F. Scott Fitzgerald", 1925, 1.5, "PDF");
            EBook book5 = new EBook("To Kill a Mockingbird", "F. Harper Lee", 1960, 1.5,"EPUB");
            EBook book6 = new EBook("Clean Code", "Robert C. Martin", 2008, 2.3, "EPUB");
        }
    }

     public void printOnlyEBooks() {
         System.out.println("\nЭлектронные книги в библиотеке:");
         EBook book4 = new EBook("The Great Gatsby", "F. Scott Fitzgerald", 1925, 1.5, "PDF");
         EBook book5 = new EBook("To Kill a Mockingbird", "F. Harper Lee", 1960, 1.5,"EPUB");
         EBook book6 = new EBook("Clean Code", "Robert C. Martin", 2008, 2.3, "EPUB");

     }
     public void addItem(LibraryMain.Printable item) {
         items.add(item);
     }
    public void printAllPrintable() {
        if (books.isEmpty()) {
            System.out.println("Библиотека пуста.");
        } else {
            System.out.println("Доступные для печати материалы в библиотеке\n:");
            for (LibraryMain.Printable book : books) {
                book.printInfo();
            }
        }
    }
}


