
import java.util.ArrayList;

public class FileMain {
    public static void main(String[] args) {
        FileIOExample fileIOExample = new FileIOExample();

        String filename = "Glubje.AAX";
        String textToWrite = "Спасибо за джингл бэллс БДСМ, Вань";


        fileIOExample.writeToFile(filename, textToWrite);


        String fileContent = fileIOExample.readFromFile(filename);


        if (fileContent != null) {
            System.out.println("Содержимое файла:");
            System.out.println(fileContent);
        }

        String bookFilename = "books.txt";

        ArrayList<Book> books = new ArrayList<>();
        books.add(new Book("1984", "George Orwell", 1949));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", 1960));
        books.add(new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925));


        fileIOExample.writeBookList(books, bookFilename);


        ArrayList<Book> readBooks = fileIOExample.readBookList(bookFilename);

        System.out.println("Список книг, прочитанных из файла:");
        for (Book book : readBooks) {
            System.out.println(book);
        }
    }
}




